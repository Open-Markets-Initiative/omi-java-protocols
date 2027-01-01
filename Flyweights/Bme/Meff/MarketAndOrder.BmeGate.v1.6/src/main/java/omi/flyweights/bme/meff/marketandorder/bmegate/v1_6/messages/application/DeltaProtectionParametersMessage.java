package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.ProductType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the DeltaProtectionParametersMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the client in Derivatives to set attributes for delta protection
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeltaProtectionParametersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delta Protection Parameters Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 4;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 6;

    /**
     * Where {@link #deltaProtectionTime()} starts, from the message's start.
     */
    public static final int DELTA_PROTECTION_TIME_OFFSET = 7;

    /**
     * Where {@link #deltaProtectionVolume()} starts, from the message's start.
     */
    public static final int DELTA_PROTECTION_VOLUME_OFFSET = 8;

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeltaProtectionParametersMessage() {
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
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Derivative type
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * Derivative type
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of seconds for Delta Protection control. Valid values: 0-60 (between 1 and 60 seconds; zero when the trader is not interested in delta protection)
     *
     * @return the value
     */
    public short deltaProtectionTime() {
        return (short) (buffer.getByte(offset + DELTA_PROTECTION_TIME_OFFSET) & 0xFF);
    }

    /**
     * Total maximum volume during DeltaProtectionTime
     *
     * @return the value
     */
    public long deltaProtectionVolume() {
        return Codec.getIntLE(buffer, offset + DELTA_PROTECTION_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestId=").append(requestId());
        builder.append(", securityGroup=").append(securityGroup());
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", deltaProtectionTime=").append(deltaProtectionTime());
        builder.append(", deltaProtectionVolume=").append(deltaProtectionVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
