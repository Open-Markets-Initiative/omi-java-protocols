package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums.DeliveryMonth;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums.SeriesStatus;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.TextView;

/**
 * Represents the InstrumentScheduleNoticeFutureMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Instrument Schedule Notice Future message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentScheduleNoticeFutureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Schedule Notice Future Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #deliveryMonth()} starts, from the message's start.
     */
    public static final int DELIVERY_MONTH_OFFSET = 7;

    /**
     * Where {@link #deliveryYearFutures()} starts, from the message's start.
     */
    public static final int DELIVERY_YEAR_FUTURES_OFFSET = 8;

    /**
     * Where {@link #deliveryDay()} starts, from the message's start.
     */
    public static final int DELIVERY_DAY_OFFSET = 10;

    /**
     * Where {@link #seriesStatus()} starts, from the message's start.
     */
    public static final int SERIES_STATUS_OFFSET = 12;

    /**
     * Where {@link #scheduledStatusChangeTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_STATUS_CHANGE_TIME_OFFSET = 13;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentScheduleNoticeFutureMessage() {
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
     * Exchange on which the quote occurred Q = Montreal
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange on which the quote occurred Q = Montreal
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Symbol for the Future Series
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Symbol for the Future Series
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Delivery month for the contract
     *
     * @return the value, or null when the protocol declares none for {@link #deliveryMonthRaw()}
     */
    public DeliveryMonth deliveryMonth() {
        return DeliveryMonth.get(deliveryMonthRaw());
    }

    /**
     * Delivery month for the contract
     *
     * @return the value as it was sent
     */
    public char deliveryMonthRaw() {
        return (char) (buffer.getByte(offset + DELIVERY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Two last digits of the delivery year of the future series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long deliveryYearFutures() {
        return Codec.getDigits(buffer, offset + DELIVERY_YEAR_FUTURES_OFFSET, 2);
    }

    /**
     * Delivery day of the future series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long deliveryDay() {
        return Codec.getDigits(buffer, offset + DELIVERY_DAY_OFFSET, 2);
    }

    /**
     * Series status of the trading instrument
     *
     * @return the value, or null when the protocol declares none for {@link #seriesStatusRaw()}
     */
    public SeriesStatus seriesStatus() {
        return SeriesStatus.get(seriesStatusRaw());
    }

    /**
     * Series status of the trading instrument
     *
     * @return the value as it was sent
     */
    public char seriesStatusRaw() {
        return (char) (buffer.getByte(offset + SERIES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Time at which the status change is scheduled. HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long scheduledStatusChangeTime() {
        return Codec.getClock(buffer, offset + SCHEDULED_STATUS_CHANGE_TIME_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        builder.append(", rootSymbol=").append(rootSymbol());
        DeliveryMonth deliveryMonth = deliveryMonth();
        if (deliveryMonth == null) {
            builder.append(", deliveryMonth=").append(deliveryMonthRaw());
        }
        else {
            builder.append(", deliveryMonth=").append(deliveryMonth.name());
        }
        builder.append(", deliveryYearFutures=");
        Codec.appendText(builder, buffer, offset + DELIVERY_YEAR_FUTURES_OFFSET, 2);
        builder.append(", deliveryDay=");
        Codec.appendText(builder, buffer, offset + DELIVERY_DAY_OFFSET, 2);
        SeriesStatus seriesStatus = seriesStatus();
        if (seriesStatus == null) {
            builder.append(", seriesStatus=").append(seriesStatusRaw());
        }
        else {
            builder.append(", seriesStatus=").append(seriesStatus.name());
        }
        builder.append(", scheduledStatusChangeTime=");
        Codec.appendText(builder, buffer, offset + SCHEDULED_STATUS_CHANGE_TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
