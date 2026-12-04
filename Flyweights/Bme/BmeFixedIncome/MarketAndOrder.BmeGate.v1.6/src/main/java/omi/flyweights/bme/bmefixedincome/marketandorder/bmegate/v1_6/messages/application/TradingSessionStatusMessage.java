package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradSesStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.TradingSessionSubId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the TradingSessionStatusMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about the session status in each Trading Mode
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
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 4;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 5;

    /**
     * Where {@link #tradSesStatus()} starts, from the message's start.
     */
    public static final int TRAD_SES_STATUS_OFFSET = 6;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 7;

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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading mode
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * Session phase
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Session phase
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Trading session status
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesStatusRaw()}
     */
    public TradSesStatus tradSesStatus() {
        return TradSesStatus.get(tradSesStatusRaw());
    }

    /**
     * Trading session status
     *
     * @return the value as it was sent
     */
    public short tradSesStatusRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        TradSesStatus tradSesStatus = tradSesStatus();
        if (tradSesStatus == null) {
            builder.append(", tradSesStatus=").append(tradSesStatusRaw());
        }
        else {
            builder.append(", tradSesStatus=").append(tradSesStatus.name());
        }
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
