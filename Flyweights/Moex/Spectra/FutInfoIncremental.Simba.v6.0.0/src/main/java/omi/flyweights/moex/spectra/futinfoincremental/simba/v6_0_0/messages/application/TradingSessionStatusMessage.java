package omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.messages.application;

import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.enums.MarketSegmentId;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.enums.TradSesEvent;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.enums.TradSesStatus;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.enums.TradingSessionId;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.types.Codec;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.types.Flyweight;
import omi.flyweights.moex.spectra.futinfoincremental.simba.v6_0_0.types.Message;

/**
 * Represents the TradingSessionStatusMessage message from the FutInfoIncremental protocol.
 *
 * <p>
 * TradingSessionStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #tradSesOpenTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_OPEN_TIME_OFFSET = 0;

    /**
     * Where {@link #tradSesCloseTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_CLOSE_TIME_OFFSET = 8;

    /**
     * Where {@link #tradSesIntermClearingStartTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_INTERM_CLEARING_START_TIME_OFFSET = 16;

    /**
     * Where {@link #tradSesIntermClearingEndTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_INTERM_CLEARING_END_TIME_OFFSET = 24;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 32;

    /**
     * Where {@link #exchangeTradingSessionIdInt32NullOptional()} starts, from the message's start.
     */
    public static final int EXCHANGE_TRADING_SESSION_ID_INT_32_NULL_OPTIONAL_OFFSET = 33;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 37;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 38;

    /**
     * Where {@link #tradSesEvent()} starts, from the message's start.
     */
    public static final int TRAD_SES_EVENT_OFFSET = 39;

    /**
     * Where {@link #tradePeriodId()} starts, from the message's start.
     */
    public static final int TRADE_PERIOD_ID_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusMessage() {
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
     * TradSesOpenTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradSesOpenTime() {
        return Codec.getLongLE(buffer, offset + TRAD_SES_OPEN_TIME_OFFSET);
    }

    /**
     * TradSesCloseTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradSesCloseTime() {
        return Codec.getLongLE(buffer, offset + TRAD_SES_CLOSE_TIME_OFFSET);
    }

    /**
     * TradSesIntermClearingStartTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradSesIntermClearingStartTime() {
        return Codec.getLongLE(buffer, offset + TRAD_SES_INTERM_CLEARING_START_TIME_OFFSET);
    }

    /**
     * TradSesIntermClearingEndTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradSesIntermClearingEndTime() {
        return Codec.getLongLE(buffer, offset + TRAD_SES_INTERM_CLEARING_END_TIME_OFFSET);
    }

    /**
     * TradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * TradingSessionID
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * ExchangeTradingSessionID
     *
     * @return the value
     */
    public int exchangeTradingSessionIdInt32NullOptional() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_TRADING_SESSION_ID_INT_32_NULL_OPTIONAL_OFFSET);
    }

    /**
     * TradSesStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesStatusRaw()}
     */
    public TradSesStatus tradSesStatus() {
        return TradSesStatus.get(tradSesStatusRaw());
    }

    /**
     * TradSesStatus
     *
     * @return the value as it was sent
     */
    public short tradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * MarketSegmentID
     *
     * @return the value, or null when the protocol declares none for {@link #marketSegmentIdRaw()}
     */
    public MarketSegmentId marketSegmentId() {
        return MarketSegmentId.get(marketSegmentIdRaw());
    }

    /**
     * MarketSegmentID
     *
     * @return the value as it was sent
     */
    public char marketSegmentIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * TradSesEvent
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesEventRaw()}
     */
    public TradSesEvent tradSesEvent() {
        return TradSesEvent.get(tradSesEventRaw());
    }

    /**
     * TradSesEvent
     *
     * @return the value as it was sent
     */
    public short tradSesEventRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_EVENT_OFFSET) & 0xFF);
    }

    /**
     * TradePeriodID
     *
     * @return the value
     */
    public long tradePeriodId() {
        return Codec.getLongLE(buffer, offset + TRADE_PERIOD_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradSesOpenTime=").append(Long.toUnsignedString(tradSesOpenTime()));
        builder.append(", tradSesCloseTime=").append(Long.toUnsignedString(tradSesCloseTime()));
        builder.append(", tradSesIntermClearingStartTime=").append(Long.toUnsignedString(tradSesIntermClearingStartTime()));
        builder.append(", tradSesIntermClearingEndTime=").append(Long.toUnsignedString(tradSesIntermClearingEndTime()));
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", exchangeTradingSessionIdInt32NullOptional=").append(exchangeTradingSessionIdInt32NullOptional());
        TradSesStatus tradSesStatus = tradSesStatus();
        if (tradSesStatus == null) {
            builder.append(", tradSesStatus=").append(tradSesStatusRaw());
        }
        else {
            builder.append(", tradSesStatus=").append(tradSesStatus.name());
        }
        MarketSegmentId marketSegmentId = marketSegmentId();
        if (marketSegmentId == null) {
            builder.append(", marketSegmentId=").append(marketSegmentIdRaw());
        }
        else {
            builder.append(", marketSegmentId=").append(marketSegmentId.name());
        }
        TradSesEvent tradSesEvent = tradSesEvent();
        if (tradSesEvent == null) {
            builder.append(", tradSesEvent=").append(tradSesEventRaw());
        }
        else {
            builder.append(", tradSesEvent=").append(tradSesEvent.name());
        }
        builder.append(", tradePeriodId=").append(tradePeriodId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
