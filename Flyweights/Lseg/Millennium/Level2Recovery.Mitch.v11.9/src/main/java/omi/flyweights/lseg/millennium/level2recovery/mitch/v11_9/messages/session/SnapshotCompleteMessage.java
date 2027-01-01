package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.session;

import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Message;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.TextView;

/**
 * Represents the SnapshotCompleteMessage message from the Level2Recovery protocol.
 *
 * <p>
 * Sent once the details of all active orders of an order book, or of every instrument in a segment, are disseminated.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #snapshotCompleteFlags()} starts, from the message's start.
     */
    public static final int SNAPSHOT_COMPLETE_FLAGS_OFFSET = 14;

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotCompleteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Sequence number from which client can build the order book, only required for instrument level requests.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Segment the request relates to. The field should contain only spaces if the Instrument ID field is populated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the request relates to. The field should contain only spaces if the Instrument ID field is populated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Instrument the request relates to. The field should contain only zeros if it does not relate to an instrument.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Snapshot Complete Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte snapshotCompleteFlags() {
        return buffer.getByte(offset + SNAPSHOT_COMPLETE_FLAGS_OFFSET);
    }

    /**
     * Unused
     *
     * @return bits 0 through 4 of {@link #snapshotCompleteFlags()}
     */
    public int snapshotCompleteFlagsUnused5() {
        return (int) (snapshotCompleteFlags() & 0x1FL);
    }

    /**
     * Firm Quote
     *
     * @return bit 5 of {@link #snapshotCompleteFlags()}
     */
    public boolean snapshotCompleteFlagsFirmQuote() {
        return ((snapshotCompleteFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * RFQ Quote
     *
     * @return bit 6 of {@link #snapshotCompleteFlags()}
     */
    public boolean snapshotCompleteFlagsRfqQuote() {
        return ((snapshotCompleteFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bit 7 of {@link #snapshotCompleteFlags()}
     */
    public boolean snapshotCompleteFlagsUnused1() {
        return ((snapshotCompleteFlags() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", segment=").append(segment());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", snapshotCompleteFlags=").append(snapshotCompleteFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
