package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Codec;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.types.Message;

/**
 * Represents the IcebergOrderRefreshMessage message from the TradingProtocol protocol.
 *
 * <p>
 * Aquis sends an Iceberg Order Refresh message to notify the Member when an iceberg order is refreshed from the non-displayed reserve quantity.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IcebergOrderRefreshMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Iceberg Order Refresh Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #origAqxOrdId()} starts, from the message's start.
     */
    public static final int ORIG_AQX_ORD_ID_OFFSET = 4;

    /**
     * Where {@link #newAqxOrdId()} starts, from the message's start.
     */
    public static final int NEW_AQX_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IcebergOrderRefreshMessage() {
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
     * Order reference number
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the original order as seen in the Aquis market data
     *
     * @return the value
     */
    public long origAqxOrdId() {
        return Codec.getIntLE(buffer, offset + ORIG_AQX_ORD_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the iceberg order refresh as seen in the Aquis market data
     *
     * @return the value
     */
    public long newAqxOrdId() {
        return Codec.getIntLE(buffer, offset + NEW_AQX_ORD_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(orderRef());
        builder.append(", origAqxOrdId=").append(origAqxOrdId());
        builder.append(", newAqxOrdId=").append(newAqxOrdId());
        builder.append(", quantity=").append(quantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
