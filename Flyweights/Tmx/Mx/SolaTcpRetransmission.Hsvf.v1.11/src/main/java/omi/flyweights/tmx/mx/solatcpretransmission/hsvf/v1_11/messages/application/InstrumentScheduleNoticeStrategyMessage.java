package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums.SeriesStatus;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.TextView;

/**
 * Represents the InstrumentScheduleNoticeStrategyMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Instrument Schedule Notice Strategy message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentScheduleNoticeStrategyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Schedule Notice Strategy Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #strategySymbol()} starts, from the message's start.
     */
    public static final int STRATEGY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #seriesStatus()} starts, from the message's start.
     */
    public static final int SERIES_STATUS_OFFSET = 31;

    /**
     * Where {@link #scheduledStatusChangeTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_STATUS_CHANGE_TIME_OFFSET = 32;

    private final TextView strategySymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentScheduleNoticeStrategyMessage() {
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
     * Identification of the strategy. The legs (underlying) are defined in message type NS
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategySymbol() {
        return strategySymbolView.wrap(buffer, offset + STRATEGY_SYMBOL_OFFSET);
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
        builder.append(", strategySymbol=").append(strategySymbol());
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
