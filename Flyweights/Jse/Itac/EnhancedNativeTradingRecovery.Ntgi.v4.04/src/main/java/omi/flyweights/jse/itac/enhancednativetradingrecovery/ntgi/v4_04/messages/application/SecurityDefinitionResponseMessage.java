package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.SecurityResponseType;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.SecurityType;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.TextView;

/**
 * Represents the SecurityDefinitionResponseMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Indicates that a Security Definition Request has been accepted or rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #securityRequestId()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 10;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 11;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 15;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 19;

    private final TextView securityRequestIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionResponseMessage() {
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
     * Security Request ID of the Security Definition Request
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityRequestId() {
        return securityRequestIdView.wrap(buffer, offset + SECURITY_REQUEST_ID_OFFSET);
    }

    /**
     * Outcome of the Security Definition Request
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * Outcome of the Security Definition Request
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Will be zero or three if login is accepted
     *
     * @return the value
     */
    public int rejectCode() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
    }

    /**
     * Identifier of the instrument the Execution Report is sent for
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Value submitted in the Security Definition Request
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Value submitted in the Security Definition Request
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityRequestId=").append(securityRequestId());
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        builder.append(", rejectCode=").append(rejectCode());
        builder.append(", securityId=").append(securityId());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
