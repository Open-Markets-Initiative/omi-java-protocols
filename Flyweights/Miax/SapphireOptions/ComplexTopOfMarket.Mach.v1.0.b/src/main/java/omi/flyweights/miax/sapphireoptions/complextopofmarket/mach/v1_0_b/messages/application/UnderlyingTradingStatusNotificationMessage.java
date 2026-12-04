package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.EventReason;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums.TradingStatus;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.TextView;

/**
 * Represents the UnderlyingTradingStatusNotificationMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This message format will be used to notify firms of changes to the trading status of all the options of an underlying.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingTradingStatusNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Trading Status Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 15;

    /**
     * Where {@link #eventReason()} starts, from the message's start.
     */
    public static final int EVENT_REASON_OFFSET = 16;

    /**
     * Where {@link #expectedEventTimeSecondsPart()} starts, from the message's start.
     */
    public static final int EXPECTED_EVENT_TIME_SECONDS_PART_OFFSET = 17;

    /**
     * Where {@link #expectedEventTimeNanoSecondsPart()} starts, from the message's start.
     */
    public static final int EXPECTED_EVENT_TIME_NANO_SECONDS_PART_OFFSET = 21;

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingTradingStatusNotificationMessage() {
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
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Trading Status value
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading Status value
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Event Reason value
     *
     * @return the value, or null when the protocol declares none for {@link #eventReasonRaw()}
     */
    public EventReason eventReason() {
        return EventReason.get(eventReasonRaw());
    }

    /**
     * Event Reason value
     *
     * @return the value as it was sent
     */
    public char eventReasonRaw() {
        return (char) (buffer.getByte(offset + EVENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Seconds portion of the expected time of the event. Always use in conjunction with the Nano-seconds part field.
     *
     * @return the value
     */
    public long expectedEventTimeSecondsPart() {
        return Codec.getIntLE(buffer, offset + EXPECTED_EVENT_TIME_SECONDS_PART_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nano-seconds portion of the expected time of the event. Specifies number of nano-seconds since the seconds specified in "Expected Event Time Seconds" field.
     *
     * @return the value
     */
    public long expectedEventTimeNanoSecondsPart() {
        return Codec.getIntLE(buffer, offset + EXPECTED_EVENT_TIME_NANO_SECONDS_PART_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        EventReason eventReason = eventReason();
        if (eventReason == null) {
            builder.append(", eventReason=").append(eventReasonRaw());
        }
        else {
            builder.append(", eventReason=").append(eventReason.name());
        }
        builder.append(", expectedEventTimeSecondsPart=").append(expectedEventTimeSecondsPart());
        builder.append(", expectedEventTimeNanoSecondsPart=").append(expectedEventTimeNanoSecondsPart());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
