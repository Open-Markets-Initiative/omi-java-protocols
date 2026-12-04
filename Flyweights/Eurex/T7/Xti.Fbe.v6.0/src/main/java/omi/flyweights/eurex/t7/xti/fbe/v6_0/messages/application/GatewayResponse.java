package omi.flyweights.eurex.t7.xti.fbe.v6_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v6_0.enums.GatewayStatus;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.enums.SecondaryGatewayStatus;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.enums.SessionMode;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.enums.TradSesMode;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.types.Message;

/**
 * Represents the GatewayResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GatewayResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gateway Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #gatewayId()} starts, from the message's start.
     */
    public static final int GATEWAY_ID_OFFSET = 26;

    /**
     * Where {@link #gatewaySubId()} starts, from the message's start.
     */
    public static final int GATEWAY_SUB_ID_OFFSET = 30;

    /**
     * Where {@link #secondaryGatewayId()} starts, from the message's start.
     */
    public static final int SECONDARY_GATEWAY_ID_OFFSET = 34;

    /**
     * Where {@link #secondaryGatewaySubId()} starts, from the message's start.
     */
    public static final int SECONDARY_GATEWAY_SUB_ID_OFFSET = 38;

    /**
     * Where {@link #gatewayStatus()} starts, from the message's start.
     */
    public static final int GATEWAY_STATUS_OFFSET = 42;

    /**
     * Where {@link #secondaryGatewayStatus()} starts, from the message's start.
     */
    public static final int SECONDARY_GATEWAY_STATUS_OFFSET = 43;

    /**
     * Where {@link #sessionMode()} starts, from the message's start.
     */
    public static final int SESSION_MODE_OFFSET = 44;

    /**
     * Where {@link #tradSesMode()} starts, from the message's start.
     */
    public static final int TRAD_SES_MODE_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GatewayResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Gateway Id
     *
     * @return the value
     */
    public long gatewayId() {
        return Codec.getIntLE(buffer, offset + GATEWAY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Gateway Sub Id
     *
     * @return the value
     */
    public long gatewaySubId() {
        return Codec.getIntLE(buffer, offset + GATEWAY_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Secondary Gateway Id
     *
     * @return the value
     */
    public long secondaryGatewayId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_GATEWAY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Secondary Gateway Sub Id
     *
     * @return the value
     */
    public long secondaryGatewaySubId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_GATEWAY_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Gateway Status
     *
     * @return the value, or null when the protocol declares none for {@link #gatewayStatusRaw()}
     */
    public GatewayStatus gatewayStatus() {
        return GatewayStatus.get(gatewayStatusRaw());
    }

    /**
     * Gateway Status
     *
     * @return the value as it was sent
     */
    public short gatewayStatusRaw() {
        return (short) (buffer.getByte(offset + GATEWAY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Secondary Gateway Status
     *
     * @return the value, or null when the protocol declares none for {@link #secondaryGatewayStatusRaw()}
     */
    public SecondaryGatewayStatus secondaryGatewayStatus() {
        return SecondaryGatewayStatus.get(secondaryGatewayStatusRaw());
    }

    /**
     * Secondary Gateway Status
     *
     * @return the value as it was sent
     */
    public short secondaryGatewayStatusRaw() {
        return (short) (buffer.getByte(offset + SECONDARY_GATEWAY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Session Mode
     *
     * @return the value, or null when the protocol declares none for {@link #sessionModeRaw()}
     */
    public SessionMode sessionMode() {
        return SessionMode.get(sessionModeRaw());
    }

    /**
     * Session Mode
     *
     * @return the value as it was sent
     */
    public short sessionModeRaw() {
        return (short) (buffer.getByte(offset + SESSION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Trad Ses Mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesModeRaw()}
     */
    public TradSesMode tradSesMode() {
        return TradSesMode.get(tradSesModeRaw());
    }

    /**
     * Trad Ses Mode
     *
     * @return the value as it was sent
     */
    public short tradSesModeRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_MODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", gatewayId=").append(gatewayId());
        builder.append(", gatewaySubId=").append(gatewaySubId());
        builder.append(", secondaryGatewayId=").append(secondaryGatewayId());
        builder.append(", secondaryGatewaySubId=").append(secondaryGatewaySubId());
        GatewayStatus gatewayStatus = gatewayStatus();
        if (gatewayStatus == null) {
            builder.append(", gatewayStatus=").append(gatewayStatusRaw());
        }
        else {
            builder.append(", gatewayStatus=").append(gatewayStatus.name());
        }
        SecondaryGatewayStatus secondaryGatewayStatus = secondaryGatewayStatus();
        if (secondaryGatewayStatus == null) {
            builder.append(", secondaryGatewayStatus=").append(secondaryGatewayStatusRaw());
        }
        else {
            builder.append(", secondaryGatewayStatus=").append(secondaryGatewayStatus.name());
        }
        SessionMode sessionMode = sessionMode();
        if (sessionMode == null) {
            builder.append(", sessionMode=").append(sessionModeRaw());
        }
        else {
            builder.append(", sessionMode=").append(sessionMode.name());
        }
        TradSesMode tradSesMode = tradSesMode();
        if (tradSesMode == null) {
            builder.append(", tradSesMode=").append(tradSesModeRaw());
        }
        else {
            builder.append(", tradSesMode=").append(tradSesMode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
