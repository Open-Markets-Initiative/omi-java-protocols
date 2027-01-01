package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.SnapshotType;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the SnapshotRequestMessage message from the MarketData protocol.
 *
 * <p>
 * Sent by the client on the recovery channel to request a snapshot of current state.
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
    public static final int BYTE_LENGTH = 30;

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
     * Where {@link #subBookFlags()} starts, from the message's start.
     */
    public static final int SUB_BOOK_FLAGS_OFFSET = 16;

    /**
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 17;

    /**
     * Where {@link #recoverFromTime()} starts, from the message's start.
     */
    public static final int RECOVER_FROM_TIME_OFFSET = 18;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 26;

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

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
     * Sequence number the snapshot should be synchronised with.
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Segment the request relates to. Contains only spaces if it does not relate to a segment.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the request relates to. Contains only spaces if it does not relate to a segment.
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
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order books a message relates to, as a bitmask. The document labels this field Sub Book, the same label it gives the single valued order book code on the trade and statistics messages; the two are different encodings. Bit 0 is the rightmost bit of the byte.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte subBookFlags() {
        return buffer.getByte(offset + SUB_BOOK_FLAGS_OFFSET);
    }

    /**
     * Regular
     *
     * @return bit 0 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsRegular() {
        return (subBookFlags() & 1L) != 0L;
    }

    /**
     * Off Book
     *
     * @return bit 1 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOffBook() {
        return ((subBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 2 through 4 of {@link #subBookFlags()}
     */
    public int subBookFlagsUnused() {
        return (int) ((subBookFlags() >>> 2) & 0x7L);
    }

    /**
     * Bulletin Board
     *
     * @return bit 5 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBulletinBoard() {
        return ((subBookFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Negotiated Trades
     *
     * @return bit 6 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsNegotiatedTrades() {
        return ((subBookFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * FX Auction
     *
     * @return bit 7 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsFxAuction() {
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
     * Sending time of the last processed trade in local server time for Trades, or the last received announcement for News. Ignored for any other snapshot type.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long recoverFromTime() {
        return Codec.getClock(buffer, offset + RECOVER_FROM_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Optional identifier used by the client to track requests sent on the recovery channel.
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
        builder.append(", instrumentId=").append(instrumentId());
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
