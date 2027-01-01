package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.SnapshotType;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.TextView;

/**
 * Represents the SnapshotRequestMessage message from the Snapshot protocol.
 *
 * <p>
 * Used by the client to request for a snapshot of the current order book on the Snapshot channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #subBookFlags()} starts, from the message's start.
     */
    public static final int SUB_BOOK_FLAGS_OFFSET = 22;

    /**
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 23;

    /**
     * Where {@link #recoverFromTime()} starts, from the message's start.
     */
    public static final int RECOVER_FROM_TIME_OFFSET = 24;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 32;

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotRequestMessage() {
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
     * Sequence number from which client can build the order book.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Segment the instrument is assigned to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the instrument is assigned to.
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
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Order books a message relates to, one bit per book. The document labels this field Sub Book, the label it also gives the single valued order book code of the trade and statistics messages; the two are different encodings.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte subBookFlags() {
        return buffer.getByte(offset + SUB_BOOK_FLAGS_OFFSET);
    }

    /**
     * Regular order book
     *
     * @return bit 0 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsRegular() {
        return (subBookFlags() & 1L) != 0L;
    }

    /**
     * Off-Book order book
     *
     * @return bit 1 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOffBook() {
        return ((subBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Block Trade order book
     *
     * @return bit 2 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBlockTrade() {
        return ((subBookFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Odd Lot order book
     *
     * @return bit 3 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOddLot() {
        return ((subBookFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Early Settlement order book
     *
     * @return bit 4 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsEarlySettlement() {
        return ((subBookFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Bulletin Board order book
     *
     * @return bit 5 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBulletinBoard() {
        return ((subBookFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Auction order book
     *
     * @return bit 6 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsAuction() {
        return ((subBookFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * All or None order book
     *
     * @return bit 7 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsAllOrNone() {
        return ((subBookFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Type of snapshot being requested.
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotTypeRaw()}
     */
    public SnapshotType snapshotType() {
        return SnapshotType.get(snapshotTypeRaw());
    }

    /**
     * Type of snapshot being requested.
     *
     * @return the value as it was sent
     */
    public short snapshotTypeRaw() {
        return (short) (buffer.getByte(offset + SNAPSHOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sending time of the last processed trade with regards to Trades (3), or of the last received announcement with regards to News (5), in local time for the server (i.e. not UTC). Ignored if the Snapshot Type is not Trades (3) or News (5).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long recoverFromTime() {
        return Codec.getClock(buffer, offset + RECOVER_FROM_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Optional identifier of the request.
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", segment=").append(segment());
        builder.append(", symbol=").append(symbol());
        builder.append(", subBookFlags=").append(subBookFlags());
        SnapshotType snapshotType = snapshotType();
        if (snapshotType == null) {
            builder.append(", snapshotType=").append(snapshotTypeRaw());
        }
        else {
            builder.append(", snapshotType=").append(snapshotType.name());
        }
        builder.append(", recoverFromTime=");
        Codec.appendText(builder, buffer, offset + RECOVER_FROM_TIME_OFFSET, 8);
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
