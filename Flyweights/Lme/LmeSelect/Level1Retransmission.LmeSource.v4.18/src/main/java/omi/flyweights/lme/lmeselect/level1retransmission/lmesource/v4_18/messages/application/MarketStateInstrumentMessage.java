package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums.TimetableControlType;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums.TradingState;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums.TradingStateCondition;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the MarketStateInstrumentMessage message from the Level1Retransmission protocol.
 *
 * <p>
 * Indicates the trading state of an individual tradable instrument. Sent when the instrument state differs from that at contract level, for example when TOM goes into Post Trade before the contract.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStateInstrumentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market State Instrument Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 2;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #timetableControlType()} starts, from the message's start.
     */
    public static final int TIMETABLE_CONTROL_TYPE_OFFSET = 18;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 19;

    /**
     * Where {@link #startTime()} starts, from the message's start.
     */
    public static final int START_TIME_OFFSET = 20;

    /**
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 28;

    /**
     * Where {@link #tradingStateCondition()} starts, from the message's start.
     */
    public static final int TRADING_STATE_CONDITION_OFFSET = 36;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 37;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView fillerStringView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStateInstrumentMessage() {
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
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time of event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Timetable Control Type.
     *
     * @return the value, or null when the protocol declares none for {@link #timetableControlTypeRaw()}
     */
    public TimetableControlType timetableControlType() {
        return TimetableControlType.get(timetableControlTypeRaw());
    }

    /**
     * Timetable Control Type.
     *
     * @return the value as it was sent
     */
    public char timetableControlTypeRaw() {
        return (char) (buffer.getByte(offset + TIMETABLE_CONTROL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trading State.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * Trading State.
     *
     * @return the value as it was sent
     */
    public short tradingStateRaw() {
        return (short) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Trading State Start Time. Zero, meaning not applicable, for Technical Halt.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long startTime() {
        return Codec.getLongLE(buffer, offset + START_TIME_OFFSET);
    }

    /**
     * Trading State End Time. Zero, meaning not applicable, for Technical Halt.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long endTime() {
        return Codec.getLongLE(buffer, offset + END_TIME_OFFSET);
    }

    /**
     * Current trading state condition.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateConditionRaw()}
     */
    public TradingStateCondition tradingStateCondition() {
        return TradingStateCondition.get(tradingStateConditionRaw());
    }

    /**
     * Current trading state condition.
     *
     * @return the value as it was sent
     */
    public char tradingStateConditionRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerString() {
        return fillerStringView.wrap(buffer, offset + FILLER_STRING_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerStringRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FILLER_STRING_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        TimetableControlType timetableControlType = timetableControlType();
        if (timetableControlType == null) {
            builder.append(", timetableControlType=").append(timetableControlTypeRaw());
        }
        else {
            builder.append(", timetableControlType=").append(timetableControlType.name());
        }
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append(", tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append(", tradingState=").append(tradingState.name());
        }
        builder.append(", startTime=").append(startTime());
        builder.append(", endTime=").append(endTime());
        TradingStateCondition tradingStateCondition = tradingStateCondition();
        if (tradingStateCondition == null) {
            builder.append(", tradingStateCondition=").append(tradingStateConditionRaw());
        }
        else {
            builder.append(", tradingStateCondition=").append(tradingStateCondition.name());
        }
        builder.append(", fillerString=").append(fillerString());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
