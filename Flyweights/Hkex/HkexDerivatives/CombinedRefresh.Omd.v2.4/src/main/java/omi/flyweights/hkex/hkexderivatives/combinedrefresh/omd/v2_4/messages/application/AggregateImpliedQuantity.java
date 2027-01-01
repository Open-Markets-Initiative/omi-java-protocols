package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.enums.Side;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Message;

/**
 * Represents the AggregateImpliedQuantity message from the CombinedRefresh protocol.
 *
 * <p>
 * Generated whenever there is an update on implied order at the given implied price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AggregateImpliedQuantity extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Aggregate Implied Quantity";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #impliedPrice()} starts, from the message's start.
     */
    public static final int IMPLIED_PRICE_OFFSET = 4;

    /**
     * Where {@link #impliedQuantity()} starts, from the message's start.
     */
    public static final int IMPLIED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AggregateImpliedQuantity() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Implied Price. Decimal places determined from Class Definition field “DecimalInPrice”. Null means N/A
     *
     * @return the value
     */
    public long impliedPrice() {
        return Codec.getLongLE(buffer, offset + IMPLIED_PRICE_OFFSET);
    }

    /**
     * Aggregated Implied Quantity at Implied Price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long impliedQuantity() {
        return Codec.getLongLE(buffer, offset + IMPLIED_QUANTITY_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", impliedPrice=").append(impliedPrice());
        builder.append(", impliedQuantity=").append(Long.toUnsignedString(impliedQuantity()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
