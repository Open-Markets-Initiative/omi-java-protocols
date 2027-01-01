package omi.databento.marketdata.normalized.dbn.v2.dispatch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import omi.databento.marketdata.normalized.dbn.v2.frames.AuthenticationResponse;
import omi.databento.marketdata.normalized.dbn.v2.frames.ChallengeRequest;
import omi.databento.marketdata.normalized.dbn.v2.frames.Greeting;
import omi.databento.marketdata.normalized.dbn.v2.frames.Metadata;
import omi.databento.marketdata.normalized.dbn.v2.frames.RecordFrame;
import omi.databento.marketdata.normalized.dbn.v2.types.ByteOps;
import omi.databento.marketdata.normalized.dbn.v2.types.Message;

/**
 * Reads one direction of a TCP connection carrying a Gateway Stream: the bytes are appended as they arrive and read as its {@link Greeting}, {@link ChallengeRequest}, {@link AuthenticationResponse}, {@link Metadata}, once each, then as each {@link RecordFrame}, each decoded once whole. It keeps what the records it opens with store (TsOut) and gives it to each {@link RecordFrame} reading it.
 *
 * <p>A record split across appends is held until the rest arrives. A record that does not decode, or a length counting fewer bytes than the field it is read from, fails the stream for good, since nothing then tells where the next record begins.</p>
 */
public final class GatewayStreamStream {

    /**
     * What {@link #measure} returns while the record's bytes have not all arrived.
     */
    private static final long MORE = -1;
    /**
     * What {@link #measure} returns for a length that is not valid.
     */
    private static final long INVALID = -2;

    private byte[] pending = new byte[0];
    private int pendingLength;
    private boolean failed;
    private int opened;
    private Greeting greeting;
    private ChallengeRequest challengeRequest;
    private AuthenticationResponse authenticationResponse;
    private Metadata metadata;
    private long tsOutStored;
    private boolean tsOutStoredKnown;

    /**
     * Creates a stream holding no bytes.
     */
    public GatewayStreamStream() {
    }

    /**
     * Gets how many bytes are held toward a record not yet whole.
     *
     * @return the bytes held
     */
    public int pendingBytes() {
        return pendingLength;
    }

    /**
     * Gets whether a record did not decode or stated a length that is not valid, after which the stream reads nothing more.
     *
     * @return whether the stream failed
     */
    public boolean isFailed() {
        return failed;
    }

    /**
     * Gets whether the stream has read every record it opens with, after which each record is a frame.
     *
     * @return whether the opening has been read
     */
    public boolean isOpened() {
        return opened == 4;
    }

    /**
     * Returns the Greeting the stream opens with.
     *
     * @return the Greeting, or null before it has been read
     */
    public Greeting greeting() {
        return greeting;
    }

    /**
     * Returns the ChallengeRequest the stream opens with.
     *
     * @return the ChallengeRequest, or null before it has been read
     */
    public ChallengeRequest challengeRequest() {
        return challengeRequest;
    }

    /**
     * Returns the AuthenticationResponse the stream opens with.
     *
     * @return the AuthenticationResponse, or null before it has been read
     */
    public AuthenticationResponse authenticationResponse() {
        return authenticationResponse;
    }

    /**
     * Returns the Metadata the stream opens with.
     *
     * @return the Metadata, or null before it has been read
     */
    public Metadata metadata() {
        return metadata;
    }

    /**
     * Appends bytes of the connection, in order, and decodes every record they complete.
     *
     * @param data the bytes holding what arrived
     * @param offset where what arrived starts
     * @param length how many bytes arrived
     * @return the records completed, in order: what the stream opens with, then frames
     * @throws IllegalStateException when the stream failed at an earlier record
     */
    public List<Message> append(byte[] data, int offset, int length) {
        if (failed) {
            throw new IllegalStateException("The stream failed at an earlier record, and cannot be resynchronized.");
        }

        if (offset < 0 || length < 0 || offset + length > data.length) {
            throw new IndexOutOfBoundsException("The bytes appended lie outside the array holding them.");
        }

        byte[] buffer = data;
        int position = offset;
        int end = offset + length;
        if (pendingLength > 0) {
            hold(data, offset, length);
            buffer = pending;
            position = 0;
            end = pendingLength;
        }

        List<Message> records = new ArrayList<>();
        while (position < end) {
            long size = measure(buffer, position, end);
            if (size == INVALID) {
                failed = true;
                break;
            }

            if (size == MORE || size > end - position) {
                break;
            }

            Message record = decode(buffer, position, (int) size);
            if (record == null) {
                failed = true;
                break;
            }

            records.add(record);
            position += (int) size;
        }

        if (buffer == pending) {
            System.arraycopy(pending, position, pending, 0, end - position);
            pendingLength = end - position;
        } else {
            pendingLength = 0;
            hold(buffer, position, end - position);
        }

        return records;
    }

    /**
     * Measures the record starting at an offset: the next the stream opens with, or a frame.
     *
     * @param data the bytes holding the record
     * @param offset where the record starts
     * @param end where the bytes held end
     * @return the record's length in bytes, {@link #MORE} while too few bytes have arrived to tell it, or {@link #INVALID}
     */
    private long measure(byte[] data, int offset, int end) {
        // Greeting
        if (opened == 0) {
            return through(data, offset, end, 0, (byte) 10);
        }

        // ChallengeRequest
        if (opened == 1) {
            return through(data, offset, end, 0, (byte) 10);
        }

        // AuthenticationResponse
        if (opened == 2) {
            return through(data, offset, end, 0, (byte) 10);
        }

        // Metadata
        if (opened == 3) {
            return stated(data, offset, end, 4, 4, true, 8, 1);
        }

        // each RecordFrame after them
        return stated(data, offset, end, 0, 1, false, 0, 4);
    }

    /**
     * Decodes the whole record starting at an offset, which must fill the bytes measured for it.
     *
     * @param data the bytes holding the record
     * @param offset where the record starts
     * @param size its length in bytes
     * @return the record, or null where it did not decode
     */
    private Message decode(byte[] data, int offset, int size) {
        if (opened == 0) {
            Greeting record = new Greeting();
            if (!record.parseFrom(data, offset, offset + size) || record.byteLength() != size) {
                return null;
            }
            greeting = record;
            opened++;
            return record;
        }

        if (opened == 1) {
            ChallengeRequest record = new ChallengeRequest();
            if (!record.parseFrom(data, offset, offset + size) || record.byteLength() != size) {
                return null;
            }
            challengeRequest = record;
            opened++;
            return record;
        }

        if (opened == 2) {
            AuthenticationResponse record = new AuthenticationResponse();
            if (!record.parseFrom(data, offset, offset + size) || record.byteLength() != size) {
                return null;
            }
            authenticationResponse = record;
            opened++;
            return record;
        }

        if (opened == 3) {
            Metadata record = new Metadata();
            if (!record.parseFrom(data, offset, offset + size) || record.byteLength() != size) {
                return null;
            }
            metadata = record;
            if (record.tsOut().hasValue()) {
                tsOutStored = record.tsOut().rawValue();
                tsOutStoredKnown = true;
            }
            opened++;
            return record;
        }

        RecordFrame frame = new RecordFrame();
        if (tsOutStoredKnown) {
            frame.tsOutStored(tsOutStored);
        }
        if (!frame.parseFrom(data, offset, offset + size) || frame.byteLength() != size) {
            return null;
        }
        return frame;
    }

    /**
     * Reads the length a field at a fixed offset states for a record.
     *
     * @param data the bytes holding the record
     * @param offset where the record starts
     * @param end where the bytes held end
     * @param at where the length field starts in the record
     * @param width the length field's width
     * @param littleEndian whether it is read least significant byte first
     * @param plus what the record's rule adds to it
     * @param times what the record's rule multiplies it by
     * @return the record's length, {@link #MORE} before the field has arrived, or {@link #INVALID} when it counts fewer bytes than reach past the field
     */
    private static long stated(byte[] data, int offset, int end, int at, int width, boolean littleEndian, int plus, int times) {
        if (end - offset < at + width) {
            return MORE;
        }

        long size = ByteOps.unsigned(data, offset + at, width, littleEndian) * times + plus;
        return size < at + width || size > Integer.MAX_VALUE ? INVALID : size;
    }

    /**
     * Measures a record through the first byte that is its terminator.
     *
     * @param data the bytes holding the record
     * @param offset where the record starts
     * @param end where the bytes held end
     * @param at where the search starts in the record
     * @param terminator the byte ending the record
     * @return the record's length, or {@link #MORE} before its terminator has arrived
     */
    private static long through(byte[] data, int offset, int end, int at, byte terminator) {
        for (int index = offset + at; index < end; index++) {
            if (data[index] == terminator) {
                return index + 1L - offset;
            }
        }

        return MORE;
    }

    private void hold(byte[] data, int offset, int length) {
        if (pendingLength + length > pending.length) {
            pending = Arrays.copyOf(pending, Math.max(pendingLength + length, pending.length * 2));
        }

        System.arraycopy(data, offset, pending, pendingLength, length);
        pendingLength += length;
    }
}
