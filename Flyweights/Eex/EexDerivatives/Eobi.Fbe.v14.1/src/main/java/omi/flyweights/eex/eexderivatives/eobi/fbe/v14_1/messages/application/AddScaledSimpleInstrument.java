package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.SecurityType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.TextView;

/**
 * Represents the AddScaledSimpleInstrument message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddScaledSimpleInstrument extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Scaled Simple Instrument";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #securityDesc()} starts, from the message's start.
     */
    public static final int SECURITY_DESC_OFFSET = 16;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 56;

    /**
     * Where {@link #quantityScalingFactor()} starts, from the message's start.
     */
    public static final int QUANTITY_SCALING_FACTOR_OFFSET = 58;

    /**
     * Where {@link #relatedSecurityId()} starts, from the message's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 64;

    private final TextView securityDescView = new TextView(40, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddScaledSimpleInstrument() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Security Desc
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDesc() {
        return securityDescView.wrap(buffer, offset + SECURITY_DESC_OFFSET);
    }

    /**
     * Security Type
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Security Type
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quantity Scaling Factor
     *
     * @return the value
     */
    public int quantityScalingFactor() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SCALING_FACTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Related Security Id
     *
     * @return the value
     */
    public long relatedSecurityId() {
        return Codec.getLongLE(buffer, offset + RELATED_SECURITY_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", securityDesc=").append(securityDesc());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", quantityScalingFactor=").append(quantityScalingFactor());
        builder.append(", relatedSecurityId=").append(relatedSecurityId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
