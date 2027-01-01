package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums.Market;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums.State;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums.StateLevel;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.enums.TradingSession;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_4.types.Message;

/**
 * Represents the MarketStatus message from the FullTickRefresh protocol.
 *
 * <p>
 * Indicates the state of the Market, Instrument Type, or Class.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #stateLevel()} starts, from the message's start.
     */
    public static final int STATE_LEVEL_OFFSET = 0;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 1;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 5;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 7;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 9;

    /**
     * Where {@link #actualStartDate()} starts, from the message's start.
     */
    public static final int ACTUAL_START_DATE_OFFSET = 21;

    /**
     * Where {@link #actualStartTime()} starts, from the message's start.
     */
    public static final int ACTUAL_START_TIME_OFFSET = 29;

    /**
     * Where {@link #plannedStartDate()} starts, from the message's start.
     */
    public static final int PLANNED_START_DATE_OFFSET = 35;

    /**
     * Where {@link #plannedStartTime()} starts, from the message's start.
     */
    public static final int PLANNED_START_TIME_OFFSET = 43;

    /**
     * Where {@link #tradingSession()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_OFFSET = 49;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatus() {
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
     * Indicates the level which a state applies to
     *
     * @return the value, or null when the protocol declares none for {@link #stateLevelRaw()}
     */
    public StateLevel stateLevel() {
        return StateLevel.get(stateLevelRaw());
    }

    /**
     * Indicates the level which a state applies to
     *
     * @return the value as it was sent
     */
    public char stateLevelRaw() {
        return (char) (buffer.getByte(offset + STATE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the value
     */
    public long instrumentClassKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Code
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Market Code
     *
     * @return the value as it was sent
     */
    public int marketRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument Group
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentGroupRaw()}
     */
    public InstrumentGroup instrumentGroup() {
        return InstrumentGroup.get(instrumentGroupRaw());
    }

    /**
     * Instrument Group
     *
     * @return the value as it was sent
     */
    public int instrumentGroupRaw() {
        return Codec.getShortLE(buffer, offset + INSTRUMENT_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * UTC Start Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long actualStartDate() {
        return Codec.getClock(buffer, offset + ACTUAL_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * UTC Start Time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long actualStartTime() {
        return Codec.getClock(buffer, offset + ACTUAL_START_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * UTC next planned Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long plannedStartDate() {
        return Codec.getClock(buffer, offset + PLANNED_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * UTC next planned time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long plannedStartTime() {
        return Codec.getClock(buffer, offset + PLANNED_START_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Business Trading State
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionRaw()}
     */
    public TradingSession tradingSession() {
        return TradingSession.get(tradingSessionRaw());
    }

    /**
     * Business Trading State
     *
     * @return the value as it was sent
     */
    public short tradingSessionRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_OFFSET) & 0xFF);
    }

    /**
     * Numeric identification of the State Type
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Numeric identification of the State Type
     *
     * @return the value as it was sent
     */
    public int stateRaw() {
        return Codec.getShortLE(buffer, offset + STATE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StateLevel stateLevel = stateLevel();
        if (stateLevel == null) {
            builder.append("stateLevel=").append(stateLevelRaw());
        }
        else {
            builder.append("stateLevel=").append(stateLevel.name());
        }
        builder.append(", instrumentClassKey=").append(instrumentClassKey());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        InstrumentGroup instrumentGroup = instrumentGroup();
        if (instrumentGroup == null) {
            builder.append(", instrumentGroup=").append(instrumentGroupRaw());
        }
        else {
            builder.append(", instrumentGroup=").append(instrumentGroup.name());
        }
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", actualStartDate=");
        Codec.appendText(builder, buffer, offset + ACTUAL_START_DATE_OFFSET, 8);
        builder.append(", actualStartTime=");
        Codec.appendText(builder, buffer, offset + ACTUAL_START_TIME_OFFSET, 6);
        builder.append(", plannedStartDate=");
        Codec.appendText(builder, buffer, offset + PLANNED_START_DATE_OFFSET, 8);
        builder.append(", plannedStartTime=");
        Codec.appendText(builder, buffer, offset + PLANNED_START_TIME_OFFSET, 6);
        TradingSession tradingSession = tradingSession();
        if (tradingSession == null) {
            builder.append(", tradingSession=").append(tradingSessionRaw());
        }
        else {
            builder.append(", tradingSession=").append(tradingSession.name());
        }
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
