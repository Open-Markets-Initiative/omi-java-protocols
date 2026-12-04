package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.PosType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the PositionReport message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Report of open positions
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PositionReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Position Report";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 0;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 30;

    /**
     * Where {@link #posType()} starts, from the message's start.
     */
    public static final int POS_TYPE_OFFSET = 31;

    /**
     * Where {@link #openPositions()} starts, from the message's start.
     */
    public static final int OPEN_POSITIONS_OFFSET = 32;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 36;

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PositionReport() {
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
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Type of quantity returned
     *
     * @return the value, or null when the protocol declares none for {@link #posTypeRaw()}
     */
    public PosType posType() {
        return PosType.get(posTypeRaw());
    }

    /**
     * Type of quantity returned
     *
     * @return the value as it was sent
     */
    public short posTypeRaw() {
        return (short) (buffer.getByte(offset + POS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of open positions
     *
     * @return the value
     */
    public long openPositions() {
        return Codec.getIntLE(buffer, offset + OPEN_POSITIONS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the trade
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("productIdentification=").append(productIdentification());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        PosType posType = posType();
        if (posType == null) {
            builder.append(", posType=").append(posTypeRaw());
        }
        else {
            builder.append(", posType=").append(posType.name());
        }
        builder.append(", openPositions=").append(openPositions());
        builder.append(", tradeId=").append(tradeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
