package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the MinimumPriceVariantClassReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Defines a single Minimum Price Variant (MPV) Class by name and identification number and provides attributes belonging to that class.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MinimumPriceVariantClassReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Minimum Price Variant Class Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #mpvClassName()} starts, from the message's start.
     */
    public static final int MPV_CLASS_NAME_OFFSET = 8;

    /**
     * Where {@link #mpvClassId()} starts, from the message's start.
     */
    public static final int MPV_CLASS_ID_OFFSET = 28;

    /**
     * Where {@link #rpimpv()} starts, from the message's start.
     */
    public static final int RPIMPV_OFFSET = 30;

    /**
     * The decimal places of {@link #rpimpv()}: its raw integer is the value times ten to this power.
     */
    public static final int RPIMPV_DECIMALS = 8;

    /**
     * Where {@link #luldmpv()} starts, from the message's start.
     */
    public static final int LULDMPV_OFFSET = 38;

    /**
     * The decimal places of {@link #luldmpv()}: its raw integer is the value times ten to this power.
     */
    public static final int LULDMPV_DECIMALS = 8;

    private final TextView mpvClassNameView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MinimumPriceVariantClassReferenceDataMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Name of the Minimum Price Variant (MPV) Class.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpvClassName() {
        return mpvClassNameView.wrap(buffer, offset + MPV_CLASS_NAME_OFFSET);
    }

    /**
     * Identification number assigned to the MPV class.
     *
     * @return the value
     */
    public int mpvClassId() {
        return Codec.getShortLE(buffer, offset + MPV_CLASS_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Numeric value of the Minimum Price Variation for Retail Price Improvement (RPI) orders for securities belonging to the MPVClass.
     *
     * @return the raw integer, the value times ten to the power of RPIMPV_DECIMALS
     */
    public long rpimpv() {
        return Codec.getLongLE(buffer, offset + RPIMPV_OFFSET);
    }

    /**
     * Numeric value of the Minimum Price Variation for LULD bands for securities belonging to the MPVClass.
     *
     * @return the raw integer, the value times ten to the power of LULDMPV_DECIMALS
     */
    public long luldmpv() {
        return Codec.getLongLE(buffer, offset + LULDMPV_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", mpvClassName=").append(mpvClassName());
        builder.append(", mpvClassId=").append(mpvClassId());
        builder.append(", rpimpv=").append(rpimpv());
        builder.append(", luldmpv=").append(luldmpv());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
