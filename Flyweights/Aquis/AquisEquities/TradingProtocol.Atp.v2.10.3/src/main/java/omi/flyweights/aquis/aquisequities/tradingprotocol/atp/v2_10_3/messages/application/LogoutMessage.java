package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums.LogoutReasonCode;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Message;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.TextView;

/**
 * Represents the LogoutMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Logout message is usually sent as a response to the Logout Request. However it may also be sent by Aquis in case of a low sequence number or other protocol violation, or for other reasons. The TCP/IP connection is closed immediately after this message has been sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #logoutReasonCode()} starts, from the message's start.
     */
    public static final int LOGOUT_REASON_CODE_OFFSET = 0;

    /**
     * Where {@link #reasonText()} starts, from the message's start.
     */
    public static final int REASON_TEXT_OFFSET = 1;

    private final TextView reasonTextView = new TextView(32, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutMessage() {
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
     * Reason code for logout
     *
     * @return the value, or null when the protocol declares none for {@link #logoutReasonCodeRaw()}
     */
    public LogoutReasonCode logoutReasonCode() {
        return LogoutReasonCode.get(logoutReasonCodeRaw());
    }

    /**
     * Reason code for logout
     *
     * @return the value as it was sent
     */
    public short logoutReasonCodeRaw() {
        return (short) (buffer.getByte(offset + LOGOUT_REASON_CODE_OFFSET) & 0xFF);
    }

    /**
     * Text describing reason for logout
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonText() {
        return reasonTextView.wrap(buffer, offset + REASON_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LogoutReasonCode logoutReasonCode = logoutReasonCode();
        if (logoutReasonCode == null) {
            builder.append("logoutReasonCode=").append(logoutReasonCodeRaw());
        }
        else {
            builder.append("logoutReasonCode=").append(logoutReasonCode.name());
        }
        builder.append(", reasonText=").append(reasonText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
