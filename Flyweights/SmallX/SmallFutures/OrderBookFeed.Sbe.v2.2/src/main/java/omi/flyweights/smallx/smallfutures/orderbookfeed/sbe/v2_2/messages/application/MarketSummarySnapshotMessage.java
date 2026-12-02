package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentTradingStatus;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.OpenPriceType;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.SettlementPriceType;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;

/**
 * Represents the MarketSummarySnapshotMessage message from the OrderBookFeed protocol.
 *
 * <p>
 * MarketSummarySnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSummarySnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Summary Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 119;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentMessageNo()} starts, from the message's start.
     */
    public static final int INSTRUMENT_MESSAGE_NO_OFFSET = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 12;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 20;

    /**
     * Where {@link #instrumentTradingStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_STATUS_OFFSET = 22;

    /**
     * Where {@link #snapshotMessageInstructions()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MESSAGE_INSTRUCTIONS_OFFSET = 23;

    /**
     * Where {@link #snapshotInstrumentsCount()} starts, from the message's start.
     */
    public static final int SNAPSHOT_INSTRUMENTS_COUNT_OFFSET = 25;

    /**
     * Where {@link #lastIncrementalMessageSeq()} starts, from the message's start.
     */
    public static final int LAST_INCREMENTAL_MESSAGE_SEQ_OFFSET = 29;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #lastTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_DECIMALS = 7;

    /**
     * Where {@link #lastTradeSize()} starts, from the message's start.
     */
    public static final int LAST_TRADE_SIZE_OFFSET = 45;

    /**
     * The decimal places of {@link #lastTradeSize()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_SIZE_DECIMALS = 0;

    /**
     * Where {@link #lastTradeTime()} starts, from the message's start.
     */
    public static final int LAST_TRADE_TIME_OFFSET = 53;

    /**
     * Where {@link #totalVolumeOptional()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OPTIONAL_OFFSET = 61;

    /**
     * The decimal places of {@link #totalVolumeOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_OPTIONAL_DECIMALS = 0;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 69;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 7;

    /**
     * Where {@link #openPriceType()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_TYPE_OFFSET = 77;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 7;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 86;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 7;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 94;

    /**
     * The decimal places of {@link #closePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_PRICE_DECIMALS = 7;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 102;

    /**
     * The decimal places of {@link #openInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_INTEREST_DECIMALS = 0;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 110;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 7;

    /**
     * Where {@link #settlementPriceType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_OFFSET = 118;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSummarySnapshotMessage() {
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
     * Number of incremental message for the instrument. Starts with 1 on instrument creation and monotonically increases with each message sent for the instrument. In snapshot messages, the number of the instrument incremental message the snapshot reflects the instrument data for
     *
     * @return the value
     */
    public long instrumentMessageNo() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_MESSAGE_NO_OFFSET);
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
     * Trading session business date
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTradingStatusRaw()}
     */
    public InstrumentTradingStatus instrumentTradingStatus() {
        return InstrumentTradingStatus.get(instrumentTradingStatusRaw());
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value as it was sent
     */
    public char instrumentTradingStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TRADING_STATUS_OFFSET) & 0xFF);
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
     * Total number of instruments in the Snapshot line publishing cycle. The number may increase within a single publishing cycle in case any instruments are created
     *
     * @return the value
     */
    public int snapshotInstrumentsCount() {
        return Codec.getIntLE(buffer, offset + SNAPSHOT_INSTRUMENTS_COUNT_OFFSET);
    }

    /**
     * Last incremental message sequence in this incarnation related to this instrument
     *
     * @return the value
     */
    public long lastIncrementalMessageSeq() {
        return Codec.getLongLE(buffer, offset + LAST_INCREMENTAL_MESSAGE_SEQ_OFFSET);
    }

    /**
     * Last traded price for the instrument
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_DECIMALS
     */
    public long lastTradePrice() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_PRICE_OFFSET);
    }

    /**
     * Size of the last trade
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_SIZE_DECIMALS
     */
    public long lastTradeSize() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_SIZE_OFFSET);
    }

    /**
     * Timestamp of the session last trade
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradeTime() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_TIME_OFFSET);
    }

    /**
     * Total traded volume for the instrument session
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_OPTIONAL_DECIMALS
     */
    public long totalVolumeOptional() {
        return Codec.getLongLE(buffer, offset + TOTAL_VOLUME_OPTIONAL_OFFSET);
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
     * Open price type
     *
     * @return the value, or null when the protocol declares none for {@link #openPriceTypeRaw()}
     */
    public OpenPriceType openPriceType() {
        return OpenPriceType.get(openPriceTypeRaw());
    }

    /**
     * Open price type
     *
     * @return the value as it was sent
     */
    public char openPriceTypeRaw() {
        return (char) (buffer.getByte(offset + OPEN_PRICE_TYPE_OFFSET) & 0xFF);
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

    /**
     * Contract open interest. Total number of long (and equally short) contract positions. Published for single instruments only
     *
     * @return the raw integer, the value times ten to the power of OPEN_INTEREST_DECIMALS
     */
    public long openInterest() {
        return Codec.getLongLE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * Settlement price for the session day. Published for single instruments only
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Settlement price type
     *
     * @return the value, or null when the protocol declares none for {@link #settlementPriceTypeRaw()}
     */
    public SettlementPriceType settlementPriceType() {
        return SettlementPriceType.get(settlementPriceTypeRaw());
    }

    /**
     * Settlement price type
     *
     * @return the value as it was sent
     */
    public char settlementPriceTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_PRICE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", instrumentMessageNo=").append(instrumentMessageNo());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        InstrumentTradingStatus instrumentTradingStatus = instrumentTradingStatus();
        if (instrumentTradingStatus == null) {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatusRaw());
        }
        else {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatus.name());
        }
        builder.append(", snapshotMessageInstructions=").append(snapshotMessageInstructions());
        builder.append(", snapshotInstrumentsCount=").append(snapshotInstrumentsCount());
        builder.append(", lastIncrementalMessageSeq=").append(lastIncrementalMessageSeq());
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", lastTradeSize=").append(lastTradeSize());
        builder.append(", lastTradeTime=").append(lastTradeTime());
        builder.append(", totalVolumeOptional=").append(totalVolumeOptional());
        builder.append(", openPrice=").append(openPrice());
        OpenPriceType openPriceType = openPriceType();
        if (openPriceType == null) {
            builder.append(", openPriceType=").append(openPriceTypeRaw());
        }
        else {
            builder.append(", openPriceType=").append(openPriceType.name());
        }
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", closePrice=").append(closePrice());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", settlementPrice=").append(settlementPrice());
        SettlementPriceType settlementPriceType = settlementPriceType();
        if (settlementPriceType == null) {
            builder.append(", settlementPriceType=").append(settlementPriceTypeRaw());
        }
        else {
            builder.append(", settlementPriceType=").append(settlementPriceType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
