package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SecurityRequestType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the SecurityDefinitionRequestMessage message from the MarketData protocol.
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
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_REQUEST_TYPE_SUBSCRIPTION_REQUEST_TYPE_ENUM_SEC_DEF_OFFSET = 8;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 9;

    private final TextView securityReqIdView = new TextView(8, (byte) '\u0000', false, true);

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
     * SecurityReqID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityReqId() {
        return securityReqIdView.wrap(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * SecurityReqID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityReqIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * SubscriptionRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionRequestTypeSubscriptionRequestTypeEnumSecDefRaw()}
     */
    public SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef() {
        return SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef.get(subscriptionRequestTypeSubscriptionRequestTypeEnumSecDefRaw());
    }

    /**
     * SubscriptionRequestType
     *
     * @return the value as it was sent
     */
    public char subscriptionRequestTypeSubscriptionRequestTypeEnumSecDefRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIPTION_REQUEST_TYPE_SUBSCRIPTION_REQUEST_TYPE_ENUM_SEC_DEF_OFFSET) & 0xFF);
    }

    /**
     * SecurityRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #securityRequestTypeRaw()}
     */
    public SecurityRequestType securityRequestType() {
        return SecurityRequestType.get(securityRequestTypeRaw());
    }

    /**
     * SecurityRequestType
     *
     * @return the value as it was sent
     */
    public char securityRequestTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef = subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef();
        if (subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef == null) {
            builder.append(", subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef=").append(subscriptionRequestTypeSubscriptionRequestTypeEnumSecDefRaw());
        }
        else {
            builder.append(", subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef=").append(subscriptionRequestTypeSubscriptionRequestTypeEnumSecDef.name());
        }
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
