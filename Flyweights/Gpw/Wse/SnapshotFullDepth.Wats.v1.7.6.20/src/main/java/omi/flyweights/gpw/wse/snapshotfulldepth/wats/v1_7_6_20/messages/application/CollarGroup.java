package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the CollarGroup message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Message defining a collar group
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CollarGroup extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Collar Group";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #orderStaticCollarTableId()} starts, from the message's start.
     */
    public static final int ORDER_STATIC_COLLAR_TABLE_ID_OFFSET = 4;

    /**
     * Where {@link #orderDynamicCollarTableId()} starts, from the message's start.
     */
    public static final int ORDER_DYNAMIC_COLLAR_TABLE_ID_OFFSET = 8;

    /**
     * Where {@link #tradeStaticCollarTableId()} starts, from the message's start.
     */
    public static final int TRADE_STATIC_COLLAR_TABLE_ID_OFFSET = 12;

    /**
     * Where {@link #tradeDynamicCollarTableId()} starts, from the message's start.
     */
    public static final int TRADE_DYNAMIC_COLLAR_TABLE_ID_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CollarGroup() {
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
     * ID of the market structure
     *
     * @return the value
     */
    public long id() {
        return Codec.getIntLE(buffer, offset + ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar table ID
     *
     * @return the value
     */
    public long orderStaticCollarTableId() {
        return Codec.getIntLE(buffer, offset + ORDER_STATIC_COLLAR_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar table ID
     *
     * @return the value
     */
    public long orderDynamicCollarTableId() {
        return Codec.getIntLE(buffer, offset + ORDER_DYNAMIC_COLLAR_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar table ID
     *
     * @return the value
     */
    public long tradeStaticCollarTableId() {
        return Codec.getIntLE(buffer, offset + TRADE_STATIC_COLLAR_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collar table ID
     *
     * @return the value
     */
    public long tradeDynamicCollarTableId() {
        return Codec.getIntLE(buffer, offset + TRADE_DYNAMIC_COLLAR_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("id=").append(id());
        builder.append(", orderStaticCollarTableId=").append(orderStaticCollarTableId());
        builder.append(", orderDynamicCollarTableId=").append(orderDynamicCollarTableId());
        builder.append(", tradeStaticCollarTableId=").append(tradeStaticCollarTableId());
        builder.append(", tradeDynamicCollarTableId=").append(tradeDynamicCollarTableId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
