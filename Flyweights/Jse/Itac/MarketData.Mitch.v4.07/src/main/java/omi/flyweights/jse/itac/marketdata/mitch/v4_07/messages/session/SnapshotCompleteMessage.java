package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.session;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.TradingStatus;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the SnapshotCompleteMessage message from the MarketData protocol.
 *
 * <p>
 * Sent by the server to mark the end of a snapshot.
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
    public static final int BYTE_LENGTH = 18;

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
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 17;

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
     * Indicated only when the message is sent as a book level complete and the Snapshot Type is Order Book or Statistics.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Indicated only when the message is sent as a book level complete and the Snapshot Type is Order Book or Statistics.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", segment=").append(segment());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", subBookFlags=").append(subBookFlags());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
