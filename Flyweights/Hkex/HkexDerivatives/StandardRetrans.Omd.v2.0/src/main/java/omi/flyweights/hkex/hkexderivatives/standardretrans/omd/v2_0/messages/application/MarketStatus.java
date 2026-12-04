package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.StateLevel;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.StatusMarket;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Message;

/**
 * Represents the MarketStatus message from the StandardRetrans protocol.
 *
 * <p>
 * Indicates the state of the Exchange, Market, Instrument Type, or Class.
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
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #stateLevel()} starts, from the message's start.
     */
    public static final int STATE_LEVEL_OFFSET = 0;

    /**
     * Where {@link #statusMarket()} starts, from the message's start.
     */
    public static final int STATUS_MARKET_OFFSET = 1;

    /**
     * Where {@link #instrumentTypeKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_KEY_OFFSET = 5;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 9;

    /**
     * Where {@link #actualStartTime()} starts, from the message's start.
     */
    public static final int ACTUAL_START_TIME_OFFSET = 17;

    /**
     * Where {@link #plannedStartTime()} starts, from the message's start.
     */
    public static final int PLANNED_START_TIME_OFFSET = 25;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 33;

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
     * Market Code
     *
     * @return the value, or null when the protocol declares none for {@link #statusMarketRaw()}
     */
    public StatusMarket statusMarket() {
        return StatusMarket.get(statusMarketRaw());
    }

    /**
     * Market Code
     *
     * @return the value as it was sent
     */
    public long statusMarketRaw() {
        return Codec.getIntLE(buffer, offset + STATUS_MARKET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A short-cut key of the Instrument Type
     *
     * @return the value
     */
    public long instrumentTypeKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_TYPE_KEY_OFFSET) & 0xFFFFFFFFL;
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
     * Actual start time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long actualStartTime() {
        return Codec.getLongLE(buffer, offset + ACTUAL_START_TIME_OFFSET);
    }

    /**
     * Next planned time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long plannedStartTime() {
        return Codec.getLongLE(buffer, offset + PLANNED_START_TIME_OFFSET);
    }

    /**
     * Numeric identification of the State Type
     *
     * @return the value
     */
    public int state() {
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
        StatusMarket statusMarket = statusMarket();
        if (statusMarket == null) {
            builder.append(", statusMarket=").append(statusMarketRaw());
        }
        else {
            builder.append(", statusMarket=").append(statusMarket.name());
        }
        builder.append(", instrumentTypeKey=").append(instrumentTypeKey());
        builder.append(", instrumentClassKey=").append(instrumentClassKey());
        builder.append(", actualStartTime=").append(actualStartTime());
        builder.append(", plannedStartTime=").append(plannedStartTime());
        builder.append(", state=").append(state());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
