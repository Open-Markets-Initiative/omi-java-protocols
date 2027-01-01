package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the OffBookTradeMessage message from the MarketData protocol.
 *
 * <p>
 * Sent for a trade agreed away from the order book and reported to the exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OffBookTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Off Book Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 22;

    /**
     * Where {@link #offBookTradeType()} starts, from the message's start.
     */
    public static final int OFF_BOOK_TRADE_TYPE_OFFSET = 30;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 34;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 42;

    /**
     * Where {@link #lastOptPx()} starts, from the message's start.
     */
    public static final int LAST_OPT_PX_OFFSET = 50;

    /**
     * The decimal places of {@link #lastOptPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_OPT_PX_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 58;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #underlyingReferencePrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_OFFSET = 66;

    /**
     * The decimal places of {@link #underlyingReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #ptCancellationFlag()} starts, from the message's start.
     */
    public static final int PT_CANCELLATION_FLAG_OFFSET = 74;

    private final TextView offBookTradeTypeView = new TextView(4, (byte) ' ', false, true);

    private final TextView ptCancellationFlagView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OffBookTradeMessage() {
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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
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
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Type of off book trade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offBookTradeType() {
        return offBookTradeTypeView.wrap(buffer, offset + OFF_BOOK_TRADE_TYPE_OFFSET);
    }

    /**
     * Type of off book trade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long offBookTradeTypeRaw() {
        return (Codec.getIntBE(buffer, offset + OFF_BOOK_TRADE_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Time the off book trade was agreed between the firms, in local server time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long tradeTime() {
        return Codec.getClock(buffer, offset + TRADE_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Date the off book trade was agreed between the firms.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradeDate() {
        return Codec.getClock(buffer, offset + TRADE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Converted price of the executed volatility of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of LAST_OPT_PX_DECIMALS
     */
    public long lastOptPx() {
        return Codec.getLongLE(buffer, offset + LAST_OPT_PX_OFFSET);
    }

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Underlying reference price related to the converted value calculated upon an options instrument trade execution. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_REFERENCE_PRICE_DECIMALS
     */
    public long underlyingReferencePrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Indicates the trade represented by the message has been cancelled. Carries CANC when set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ptCancellationFlag() {
        return ptCancellationFlagView.wrap(buffer, offset + PT_CANCELLATION_FLAG_OFFSET);
    }

    /**
     * Indicates the trade represented by the message has been cancelled. Carries CANC when set.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ptCancellationFlagRaw() {
        return (Codec.getIntBE(buffer, offset + PT_CANCELLATION_FLAG_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", offBookTradeType=").append(offBookTradeType());
        builder.append(", tradeTime=");
        Codec.appendText(builder, buffer, offset + TRADE_TIME_OFFSET, 8);
        builder.append(", tradeDate=");
        Codec.appendText(builder, buffer, offset + TRADE_DATE_OFFSET, 8);
        builder.append(", lastOptPx=").append(lastOptPx());
        builder.append(", volatility=").append(volatility());
        builder.append(", underlyingReferencePrice=").append(underlyingReferencePrice());
        builder.append(", ptCancellationFlag=").append(ptCancellationFlag());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
