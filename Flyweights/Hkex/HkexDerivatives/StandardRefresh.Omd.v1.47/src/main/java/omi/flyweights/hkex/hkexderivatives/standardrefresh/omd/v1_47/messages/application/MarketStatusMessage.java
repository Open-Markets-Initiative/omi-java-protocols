package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums.Instrument;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums.Market;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums.Priority;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums.State;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums.StateLevel;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.types.TextView;

/**
 * Represents the MarketStatusMessage message from the StandardRefresh protocol.
 *
 * <p>
 * The Market Status message can be used to derive the active state of a series
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #stateLevel()} starts, from the message's start.
     */
    public static final int STATE_LEVEL_OFFSET = 0;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 2;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 3;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 8;

    /**
     * Where {@link #actualStartDate()} starts, from the message's start.
     */
    public static final int ACTUAL_START_DATE_OFFSET = 12;

    /**
     * Where {@link #actualStartTime()} starts, from the message's start.
     */
    public static final int ACTUAL_START_TIME_OFFSET = 20;

    /**
     * Where {@link #plannedStartDate()} starts, from the message's start.
     */
    public static final int PLANNED_START_DATE_OFFSET = 26;

    /**
     * Where {@link #plannedStartTime()} starts, from the message's start.
     */
    public static final int PLANNED_START_TIME_OFFSET = 34;

    /**
     * Where {@link #secondsToStateChange()} starts, from the message's start.
     */
    public static final int SECONDS_TO_STATE_CHANGE_OFFSET = 40;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 42;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 44;

    private final TextView actualStartDateView = new TextView(8, (byte) ' ', false, true);

    private final TextView actualStartTimeView = new TextView(6, (byte) ' ', false, true);

    private final TextView plannedStartDateView = new TextView(8, (byte) ' ', false, true);

    private final TextView plannedStartTimeView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusMessage() {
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
     * Indicates the level which a state applies
     *
     * @return the value, or null when the protocol declares none for {@link #stateLevelRaw()}
     */
    public StateLevel stateLevel() {
        return StateLevel.get(stateLevelRaw());
    }

    /**
     * Indicates the level which a state applies
     *
     * @return the value as it was sent
     */
    public int stateLevelRaw() {
        return Codec.getShortLE(buffer, offset + STATE_LEVEL_OFFSET) & 0xFFFF;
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
    public short marketRaw() {
        return (short) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Instrument Group
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentRaw()}
     */
    public Instrument instrument() {
        return Instrument.get(instrumentRaw());
    }

    /**
     * Instrument Group
     *
     * @return the value as it was sent
     */
    public short instrumentRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Numerical identifier of the Underlying This
     *
     * @return the value
     */
    public int commodityCode() {
        return Codec.getShortLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * UTC Start Date
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView actualStartDate() {
        return actualStartDateView.wrap(buffer, offset + ACTUAL_START_DATE_OFFSET);
    }

    /**
     * UTC Start Time If specified it is a
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView actualStartTime() {
        return actualStartTimeView.wrap(buffer, offset + ACTUAL_START_TIME_OFFSET);
    }

    /**
     * UTC next planned Date
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView plannedStartDate() {
        return plannedStartDateView.wrap(buffer, offset + PLANNED_START_DATE_OFFSET);
    }

    /**
     * UTC next planned time
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView plannedStartTime() {
        return plannedStartTimeView.wrap(buffer, offset + PLANNED_START_TIME_OFFSET);
    }

    /**
     * Number of seconds to the next
     *
     * @return the value
     */
    public int secondsToStateChange() {
        return Codec.getShortLE(buffer, offset + SECONDS_TO_STATE_CHANGE_OFFSET) & 0xFFFF;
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

    /**
     * Priority
     *
     * @return the value, or null when the protocol declares none for {@link #priorityRaw()}
     */
    public Priority priority() {
        return Priority.get(priorityRaw());
    }

    /**
     * Priority
     *
     * @return the value as it was sent
     */
    public short priorityRaw() {
        return (short) (buffer.getByte(offset + PRIORITY_OFFSET) & 0xFF);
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
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        Instrument instrument = instrument();
        if (instrument == null) {
            builder.append(", instrument=").append(instrumentRaw());
        }
        else {
            builder.append(", instrument=").append(instrument.name());
        }
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", actualStartDate=").append(actualStartDate());
        builder.append(", actualStartTime=").append(actualStartTime());
        builder.append(", plannedStartDate=").append(plannedStartDate());
        builder.append(", plannedStartTime=").append(plannedStartTime());
        builder.append(", secondsToStateChange=").append(secondsToStateChange());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        Priority priority = priority();
        if (priority == null) {
            builder.append(", priority=").append(priorityRaw());
        }
        else {
            builder.append(", priority=").append(priority.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
