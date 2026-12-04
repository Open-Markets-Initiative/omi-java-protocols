package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.IndexLevelCode;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the RealTimeIndex message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Message providing real-time index values for instruments
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RealTimeIndex extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Real Time Index";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #indexLevelCode()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_CODE_OFFSET = 4;

    /**
     * Where {@link #numOfActiveInstruments()} starts, from the message's start.
     */
    public static final int NUM_OF_ACTIVE_INSTRUMENTS_OFFSET = 5;

    /**
     * Where {@link #indIndexOpeningPortfolio()} starts, from the message's start.
     */
    public static final int IND_INDEX_OPENING_PORTFOLIO_OFFSET = 7;

    /**
     * The decimal places of {@link #indIndexOpeningPortfolio()}: its raw integer is the value times ten to this power.
     */
    public static final int IND_INDEX_OPENING_PORTFOLIO_DECIMALS = 8;

    /**
     * Where {@link #indexValue()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_OFFSET = 15;

    /**
     * The decimal places of {@link #indexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_DECIMALS = 8;

    /**
     * Where {@link #pctChangeIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET = 23;

    /**
     * The decimal places of {@link #pctChangeIndexValPrevSession()}: its raw integer is the value times ten to this power.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_DECIMALS = 8;

    /**
     * Where {@link #sessionLow()} starts, from the message's start.
     */
    public static final int SESSION_LOW_OFFSET = 31;

    /**
     * The decimal places of {@link #sessionLow()}: its raw integer is the value times ten to this power.
     */
    public static final int SESSION_LOW_DECIMALS = 8;

    /**
     * Where {@link #sessionHigh()} starts, from the message's start.
     */
    public static final int SESSION_HIGH_OFFSET = 39;

    /**
     * The decimal places of {@link #sessionHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int SESSION_HIGH_DECIMALS = 8;

    /**
     * Where {@link #presenceFlagsRealTimeIndexPresenceFlags()} starts, from the message's start.
     */
    public static final int PRESENCE_FLAGS_REAL_TIME_INDEX_PRESENCE_FLAGS_OFFSET = 47;

    /**
     * Where {@link #tradingValue()} starts, from the message's start.
     */
    public static final int TRADING_VALUE_OFFSET = 48;

    /**
     * The decimal places of {@link #tradingValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_VALUE_DECIMALS = 2;

    /**
     * Where {@link #indexValueBid()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_BID_OFFSET = 56;

    /**
     * The decimal places of {@link #indexValueBid()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_BID_DECIMALS = 8;

    /**
     * Where {@link #indexValueAsk()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_ASK_OFFSET = 64;

    /**
     * The decimal places of {@link #indexValueAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_ASK_DECIMALS = 8;

    /**
     * Where {@link #midSpreadIndex()} starts, from the message's start.
     */
    public static final int MID_SPREAD_INDEX_OFFSET = 72;

    /**
     * The decimal places of {@link #midSpreadIndex()}: its raw integer is the value times ten to this power.
     */
    public static final int MID_SPREAD_INDEX_DECIMALS = 8;

    /**
     * Where {@link #differenceCentralSpread()} starts, from the message's start.
     */
    public static final int DIFFERENCE_CENTRAL_SPREAD_OFFSET = 80;

    /**
     * The decimal places of {@link #differenceCentralSpread()}: its raw integer is the value times ten to this power.
     */
    public static final int DIFFERENCE_CENTRAL_SPREAD_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RealTimeIndex() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Level of the index
     *
     * @return the value, or null when the protocol declares none for {@link #indexLevelCodeRaw()}
     */
    public IndexLevelCode indexLevelCode() {
        return IndexLevelCode.get(indexLevelCodeRaw());
    }

    /**
     * Level of the index
     *
     * @return the value as it was sent
     */
    public short indexLevelCodeRaw() {
        return (short) (buffer.getByte(offset + INDEX_LEVEL_CODE_OFFSET) & 0xFF);
    }

    /**
     * Number of instruments – participants of the index, for which the quotation was set during the session
     *
     * @return the value
     */
    public int numOfActiveInstruments() {
        return Codec.getShortLE(buffer, offset + NUM_OF_ACTIVE_INSTRUMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * Indicator of the index opening portfolio W(t)
     *
     * @return the raw integer, the value times ten to the power of IND_INDEX_OPENING_PORTFOLIO_DECIMALS
     */
    public long indIndexOpeningPortfolio() {
        return Codec.getLongLE(buffer, offset + IND_INDEX_OPENING_PORTFOLIO_OFFSET);
    }

    /**
     * The value of the last level for the index according to the definition provided in the indexLevelCode
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_DECIMALS
     */
    public long indexValue() {
        return Codec.getLongLE(buffer, offset + INDEX_VALUE_OFFSET);
    }

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session
     *
     * @return the raw integer, the value times ten to the power of PCT_CHANGE_INDEX_VAL_PREV_SESSION_DECIMALS
     */
    public long pctChangeIndexValPrevSession() {
        return Codec.getLongLE(buffer, offset + PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET);
    }

    /**
     * Lowest value of the day
     *
     * @return the raw integer, the value times ten to the power of SESSION_LOW_DECIMALS
     */
    public long sessionLow() {
        return Codec.getLongLE(buffer, offset + SESSION_LOW_OFFSET);
    }

    /**
     * Highest value of the day
     *
     * @return the raw integer, the value times ten to the power of SESSION_HIGH_DECIMALS
     */
    public long sessionHigh() {
        return Codec.getLongLE(buffer, offset + SESSION_HIGH_OFFSET);
    }

    /**
     * Indicates presence of values within RealTimeIndex fields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte presenceFlagsRealTimeIndexPresenceFlags() {
        return buffer.getByte(offset + PRESENCE_FLAGS_REAL_TIME_INDEX_PRESENCE_FLAGS_OFFSET);
    }

    /**
     * Has Trading Value
     *
     * @return bit 0 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public boolean presenceFlagsRealTimeIndexPresenceFlagsHasTradingValue() {
        return (presenceFlagsRealTimeIndexPresenceFlags() & 1L) != 0L;
    }

    /**
     * Has Index Value Bid
     *
     * @return bit 1 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public boolean presenceFlagsRealTimeIndexPresenceFlagsHasIndexValueBid() {
        return ((presenceFlagsRealTimeIndexPresenceFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Has Index Value Ask
     *
     * @return bit 2 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public boolean presenceFlagsRealTimeIndexPresenceFlagsHasIndexValueAsk() {
        return ((presenceFlagsRealTimeIndexPresenceFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Has Mid Spread Index
     *
     * @return bit 3 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public boolean presenceFlagsRealTimeIndexPresenceFlagsHasMidSpreadIndex() {
        return ((presenceFlagsRealTimeIndexPresenceFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Has Difference Central Spread
     *
     * @return bit 4 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public boolean presenceFlagsRealTimeIndexPresenceFlagsHasDifferenceCentralSpread() {
        return ((presenceFlagsRealTimeIndexPresenceFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 5 through 7 of {@link #presenceFlagsRealTimeIndexPresenceFlags()}
     */
    public int presenceFlagsRealTimeIndexPresenceFlagsReserved() {
        return (int) ((presenceFlagsRealTimeIndexPresenceFlags() >>> 5) & 0x7L);
    }

    /**
     * Value of trading in the instruments from the given index
     *
     * @return the raw integer, the value times ten to the power of TRADING_VALUE_DECIMALS
     */
    public long tradingValue() {
        return Codec.getLongLE(buffer, offset + TRADING_VALUE_OFFSET);
    }

    /**
     * Value of the buy index based on the best sell offers of instruments
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_BID_DECIMALS
     */
    public long indexValueBid() {
        return Codec.getLongLE(buffer, offset + INDEX_VALUE_BID_OFFSET);
    }

    /**
     * Value of the sell index based on the best sell offers of instruments
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_ASK_DECIMALS
     */
    public long indexValueAsk() {
        return Codec.getLongLE(buffer, offset + INDEX_VALUE_ASK_OFFSET);
    }

    /**
     * Mean of indexValueBid and indexValueAsk
     *
     * @return the raw integer, the value times ten to the power of MID_SPREAD_INDEX_DECIMALS
     */
    public long midSpreadIndex() {
        return Codec.getLongLE(buffer, offset + MID_SPREAD_INDEX_OFFSET);
    }

    /**
     * The point difference between midSpreadIndex and indexValue
     *
     * @return the raw integer, the value times ten to the power of DIFFERENCE_CENTRAL_SPREAD_DECIMALS
     */
    public long differenceCentralSpread() {
        return Codec.getLongLE(buffer, offset + DIFFERENCE_CENTRAL_SPREAD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        IndexLevelCode indexLevelCode = indexLevelCode();
        if (indexLevelCode == null) {
            builder.append(", indexLevelCode=").append(indexLevelCodeRaw());
        }
        else {
            builder.append(", indexLevelCode=").append(indexLevelCode.name());
        }
        builder.append(", numOfActiveInstruments=").append(numOfActiveInstruments());
        builder.append(", indIndexOpeningPortfolio=").append(indIndexOpeningPortfolio());
        builder.append(", indexValue=").append(indexValue());
        builder.append(", pctChangeIndexValPrevSession=").append(pctChangeIndexValPrevSession());
        builder.append(", sessionLow=").append(sessionLow());
        builder.append(", sessionHigh=").append(sessionHigh());
        builder.append(", presenceFlagsRealTimeIndexPresenceFlags=").append(presenceFlagsRealTimeIndexPresenceFlags());
        builder.append(", tradingValue=").append(tradingValue());
        builder.append(", indexValueBid=").append(indexValueBid());
        builder.append(", indexValueAsk=").append(indexValueAsk());
        builder.append(", midSpreadIndex=").append(midSpreadIndex());
        builder.append(", differenceCentralSpread=").append(differenceCentralSpread());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
