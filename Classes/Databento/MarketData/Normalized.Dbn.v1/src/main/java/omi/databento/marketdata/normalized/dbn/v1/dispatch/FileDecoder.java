package omi.databento.marketdata.normalized.dbn.v1.dispatch;

import java.util.ArrayList;
import java.util.List;
import omi.databento.marketdata.normalized.dbn.v1.frames.Metadata;
import omi.databento.marketdata.normalized.dbn.v1.frames.RecordFrame;

/**
 * Reads a File: its {@link Metadata}, once, then each {@link RecordFrame} until its bytes end, each sized by its own length. It keeps what the records it reads store for the rest of the file (TsOut) and gives it to each {@link RecordFrame} reading it.
 *
 * <p>A frame that does not decode stops the file, since its length is what says where the next begins. A decoder is reused by starting it again; each frame it returns is a new instance.</p>
 */
public final class FileDecoder {

    /**
     * What a whole file decoded to.
     *
     * @param metadata the Metadata the file leads with, or null where it did not decode
     * @param frames the frames decoded, in file order
     * @param complete whether every byte of the file was read into a record
     */
    public record Decoded(Metadata metadata, List<RecordFrame> frames, boolean complete) {
    }

    private byte[] data = new byte[0];
    private int position;
    private int end;
    private boolean started;
    private boolean failed;
    private Metadata metadata;
    private long tsOutStored;
    private boolean tsOutStoredKnown;

    /**
     * Starts reading a file: reads what it leads with, after which {@link #next()} returns its frames.
     *
     * @param data the bytes holding the file
     * @param offset where the file starts
     * @param length how many bytes it takes
     * @return true when what it leads with decoded
     * @throws IndexOutOfBoundsException when the range lies outside the bytes
     */
    public boolean start(byte[] data, int offset, int length) {
        java.util.Objects.checkFromIndexSize(offset, length, data.length);
        this.data = data;
        this.position = offset;
        this.end = offset + length;
        this.started = true;
        this.failed = false;
        this.tsOutStoredKnown = false;
        Metadata metadata = new Metadata();
        if (!metadata.parseFrom(data, position, end)) {
            this.metadata = null;
            this.failed = true;
            return false;
        }
        this.metadata = metadata;
        if (metadata.tsOut().hasValue()) {
            tsOutStored = metadata.tsOut().rawValue();
            tsOutStoredKnown = true;
        }
        position += metadata.byteLength();
        return true;
    }

    /**
     * Returns the Metadata the file leads with.
     *
     * @return the Metadata, or null before a start or where it did not decode
     */
    public Metadata metadata() {
        return metadata;
    }

    /**
     * Reads the next frame, handing it what the file has stored so far.
     *
     * @return the frame, or null where the file has ended or a frame did not decode, as {@link #failed()} tells
     * @throws IllegalStateException before a start
     */
    public RecordFrame next() {
        if (!started) {
            throw new IllegalStateException("start the decoder before reading frames");
        }
        if (failed || end - position < RecordFrame.MINIMUM_BYTE_LENGTH) {
            return null;
        }
        RecordFrame frame = new RecordFrame();
        if (tsOutStoredKnown) {
            frame.tsOutStored(tsOutStored);
        }
        if (!frame.parseFrom(data, position, end)) {
            failed = true;
            return null;
        }
        position += frame.byteLength();
        return frame;
    }

    /**
     * Tells whether a record the file holds did not decode, which ends it.
     *
     * @return true when a record did not decode
     */
    public boolean failed() {
        return failed;
    }

    /**
     * Tells whether every byte of the file has been read into a record.
     *
     * @return true when no record failed and no bytes remain
     */
    public boolean complete() {
        return started && !failed && position == end;
    }

    /**
     * Returns where the next frame would start.
     *
     * @return the position in the bytes
     */
    public int position() {
        return position;
    }

    /**
     * Decodes a whole file.
     *
     * @param data the bytes holding the file
     * @param offset where the file starts
     * @param length how many bytes it takes
     * @return what it decoded to
     * @throws IndexOutOfBoundsException when the range lies outside the bytes
     */
    public static Decoded decode(byte[] data, int offset, int length) {
        FileDecoder decoder = new FileDecoder();
        List<RecordFrame> frames = new ArrayList<>();
        if (decoder.start(data, offset, length)) {
            for (RecordFrame frame = decoder.next(); frame != null; frame = decoder.next()) {
                frames.add(frame);
            }
        }
        return new Decoded(decoder.metadata(), frames, decoder.complete());
    }
}
