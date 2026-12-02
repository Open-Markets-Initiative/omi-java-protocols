package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.TextView;

/**
 * Represents the IndexValueSnapshotMessage message from the OrderBookFeed protocol.
 *
 * <p>
 * Contains the last calculated index value and the most recent Open-High-Low-Close values
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexValueSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Value Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 4;

    /**
     * Where {@link #snapshotMessageInstructions()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MESSAGE_INSTRUCTIONS_OFFSET = 12;

    /**
     * Where {@link #indexCount()} starts, from the message's start.
     */
    public static final int INDEX_COUNT_OFFSET = 14;

    /**
     * Where {@link #indexSymbol()} starts, from the message's start.
     */
    public static final int INDEX_SYMBOL_OFFSET = 18;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 38;

    /**
     * The decimal places of {@link #value()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_DECIMALS = 7;

    /**
     * Where {@link #sessionDate()} starts, from the message's start.
     */
    public static final int SESSION_DATE_OFFSET = 46;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 7;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 7;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 7;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 72;

    /**
     * The decimal places of {@link #closePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_PRICE_DECIMALS = 7;

    private final TextView indexSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexValueSnapshotMessage() {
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
     * Unique numeric identifier of the instrument, or of the index in the Index Snapshot Message
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Message event timestamp; in snapshot messages, the last instrument incremental message event timestamp; in the Index Snapshot Message, the index value calculation time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Bit set of snapshot line message flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short snapshotMessageInstructions() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_MESSAGE_INSTRUCTIONS_OFFSET);
    }

    /**
     * 2 unused bits
     *
     * @return bits 0 through 1 of {@link #snapshotMessageInstructions()}
     */
    public int snapshotMessageInstructionsUnusedBits1To() {
        return (int) (snapshotMessageInstructions() & 0x3L);
    }

    /**
     * Set in the first message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 2 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsInstrumentBegin() {
        return ((snapshotMessageInstructions() >>> 2) & 1L) != 0L;
    }

    /**
     * Set in the last message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 3 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsInstrumentEnd() {
        return ((snapshotMessageInstructions() >>> 3) & 1L) != 0L;
    }

    /**
     * Set in the first Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 4 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsBookBegin() {
        return ((snapshotMessageInstructions() >>> 4) & 1L) != 0L;
    }

    /**
     * Set in the last Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 5 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsBookEnd() {
        return ((snapshotMessageInstructions() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 6 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsUnusedBit() {
        return ((snapshotMessageInstructions() >>> 6) & 1L) != 0L;
    }

    /**
     * Marks the first message of a single snapshot replay in a line
     *
     * @return bit 7 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsSnapshotBegin() {
        return ((snapshotMessageInstructions() >>> 7) & 1L) != 0L;
    }

    /**
     * Marks the last message of a single snapshot replay in a line
     *
     * @return bit 8 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsSnapshotEnd() {
        return ((snapshotMessageInstructions() >>> 8) & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 9 through 15 of {@link #snapshotMessageInstructions()}
     */
    public int snapshotMessageInstructionsReserved10To() {
        return (int) ((snapshotMessageInstructions() >>> 9) & 0x7FL);
    }

    /**
     * Total number of indices in the line publishing cycle
     *
     * @return the value
     */
    public int indexCount() {
        return Codec.getIntLE(buffer, offset + INDEX_COUNT_OFFSET);
    }

    /**
     * Index symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSymbol() {
        return indexSymbolView.wrap(buffer, offset + INDEX_SYMBOL_OFFSET);
    }

    /**
     * Last index value
     *
     * @return the raw integer, the value times ten to the power of VALUE_DECIMALS
     */
    public long value() {
        return Codec.getLongLE(buffer, offset + VALUE_OFFSET);
    }

    /**
     * Index session date
     *
     * @return the value
     */
    public int sessionDate() {
        return Codec.getShortLE(buffer, offset + SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * The session opening price; can be indicative. In the Index Snapshot Message, the first index value calculated for a day
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongLE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Highest traded price for the session. In the Index Snapshot Message, the highest index value for the day
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest trade price for the summary date. In the Index Snapshot Message, the lowest index value for the day
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Closing price for the summary date. In the Index Snapshot Message, the last index value for the day
     *
     * @return the raw integer, the value times ten to the power of CLOSE_PRICE_DECIMALS
     */
    public long closePrice() {
        return Codec.getLongLE(buffer, offset + CLOSE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", snapshotMessageInstructions=").append(snapshotMessageInstructions());
        builder.append(", indexCount=").append(indexCount());
        builder.append(", indexSymbol=").append(indexSymbol());
        builder.append(", value=").append(value());
        builder.append(", sessionDate=").append(sessionDate());
        builder.append(", openPrice=").append(openPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", closePrice=").append(closePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
