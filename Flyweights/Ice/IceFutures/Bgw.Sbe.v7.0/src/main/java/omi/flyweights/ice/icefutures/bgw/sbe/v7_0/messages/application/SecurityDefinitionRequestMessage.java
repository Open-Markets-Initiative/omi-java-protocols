package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityRequestType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the SecurityDefinitionRequestMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 4;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequestMessage() {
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
     * securityReqID
     *
     * @return the value
     */
    public int securityReqId() {
        return Codec.getIntLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #securityRequestTypeRaw()}
     */
    public SecurityRequestType securityRequestType() {
        return SecurityRequestType.get(securityRequestTypeRaw());
    }

    /**
     * securityRequestType
     *
     * @return the value as it was sent
     */
    public short securityRequestTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeId() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        builder.append(", marketTypeId=").append(marketTypeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
