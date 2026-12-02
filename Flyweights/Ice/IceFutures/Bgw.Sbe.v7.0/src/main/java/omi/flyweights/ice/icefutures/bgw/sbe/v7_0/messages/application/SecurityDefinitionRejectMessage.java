package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityRequestType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityResponseType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityTypeOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the SecurityDefinitionRejectMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 115;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 4;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 5;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 6;

    /**
     * Where {@link #securityTypeOptional()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OPTIONAL_OFFSET = 10;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 11;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 15;

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRejectMessage() {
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
     * securityResponseType
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * securityResponseType
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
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

    /**
     * securityType
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeOptionalRaw()}
     */
    public SecurityTypeOptional securityTypeOptional() {
        return SecurityTypeOptional.get(securityTypeOptionalRaw());
    }

    /**
     * securityType
     *
     * @return the value as it was sent
     */
    public short securityTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        builder.append(", marketTypeId=").append(marketTypeId());
        SecurityTypeOptional securityTypeOptional = securityTypeOptional();
        if (securityTypeOptional == null) {
            builder.append(", securityTypeOptional=").append(securityTypeOptionalRaw());
        }
        else {
            builder.append(", securityTypeOptional=").append(securityTypeOptional.name());
        }
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
