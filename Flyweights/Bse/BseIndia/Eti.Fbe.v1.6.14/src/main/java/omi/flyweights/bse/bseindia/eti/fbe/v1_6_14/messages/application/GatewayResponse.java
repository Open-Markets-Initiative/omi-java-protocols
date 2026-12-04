package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SessionMode;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TradSesMode;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the GatewayResponse message from the Eti protocol.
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
    public static final int BYTE_LENGTH = 98;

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
     * Where {@link #sessionMode()} starts, from the message's start.
     */
    public static final int SESSION_MODE_OFFSET = 42;

    /**
     * Where {@link #tradSesMode()} starts, from the message's start.
     */
    public static final int TRAD_SES_MODE_OFFSET = 43;

    /**
     * Where {@link #securityKey()} starts, from the message's start.
     */
    public static final int SECURITY_KEY_OFFSET = 44;

    /**
     * Where {@link #initializationVector()} starts, from the message's start.
     */
    public static final int INITIALIZATION_VECTOR_OFFSET = 76;

    private final TextView securityKeyView = new TextView(32, (byte) ' ', false, true);

    private final TextView initializationVectorView = new TextView(16, (byte) ' ', false, true);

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

    /**
     * Security Key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityKey() {
        return securityKeyView.wrap(buffer, offset + SECURITY_KEY_OFFSET);
    }

    /**
     * Initialization Vector
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView initializationVector() {
        return initializationVectorView.wrap(buffer, offset + INITIALIZATION_VECTOR_OFFSET);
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
        builder.append(", securityKey=").append(securityKey());
        builder.append(", initializationVector=").append(initializationVector());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
