package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.messages.application;

import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Codec;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Flyweight;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Message;

/**
 * Represents the IcebergOrderRefreshMessage message from the TradingProtocol protocol.
 *
 * <p>
 * A2X sends an Iceberg Order Refresh message to notify the Member when an iceberg order is refreshed from the non-displayed reserve quantity.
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
     * Where {@link #origA2xOrdId()} starts, from the message's start.
     */
    public static final int ORIG_A_2X_ORD_ID_OFFSET = 4;

    /**
     * Where {@link #newA2xOrdId()} starts, from the message's start.
     */
    public static final int NEW_A_2X_ORD_ID_OFFSET = 8;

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
     * The ID of the original order as seen in the A2X market data
     *
     * @return the value
     */
    public long origA2xOrdId() {
        return Codec.getIntLE(buffer, offset + ORIG_A_2X_ORD_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the Iceberg order refresh as seen in the A2X market data
     *
     * @return the value
     */
    public long newA2xOrdId() {
        return Codec.getIntLE(buffer, offset + NEW_A_2X_ORD_ID_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", origA2xOrdId=").append(origA2xOrdId());
        builder.append(", newA2xOrdId=").append(newA2xOrdId());
        builder.append(", quantity=").append(quantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
