package omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.enums.RestatementReason;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Codec;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Flyweight;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;

/**
 * Represents the OrderRestatedMessage message from the Seed protocol.
 *
 * <p>
 * Informational message from the Exchange. Sent when the Exchange performs work on the Member's order, such as repricing after entry or a reserve replenishment. For a replenishment, the OrderId refers to the new displayed portion of the order. For a repricing, the OrderId is the new OrderId for the entire order. This message is informational.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRestatedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Restated Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #orderRestatedPresenceBits()} starts, from the message's start.
     */
    public static final int ORDER_RESTATED_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 9;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 17;

    /**
     * Where {@link #restatementReason()} starts, from the message's start.
     */
    public static final int RESTATEMENT_REASON_OFFSET = 25;

    /**
     * Where {@link #orderRestatedRankPrice()} starts, from the message's start.
     */
    public static final int ORDER_RESTATED_RANK_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #orderRestatedRankPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_RESTATED_RANK_PRICE_DECIMALS = 8;

    /**
     * The decimal places of {@link #orderRestatedDisplayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_RESTATED_DISPLAY_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRestatedMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedRankPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasOrderRestatedDisplayPrice()) {
            length += 8;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasDisplayQty()) {
            length += 4;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderRestatedPresenceBits() {
        return buffer.getByte(offset + ORDER_RESTATED_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when orderRestatedRankPrice is present.
     *
     * @return bit 0 of {@link #orderRestatedPresenceBits()}
     */
    public boolean orderRestatedPresenceBitsHasOrderRestatedRankPrice() {
        return (orderRestatedPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when orderRestatedDisplayPrice is present.
     *
     * @return bit 1 of {@link #orderRestatedPresenceBits()}
     */
    public boolean orderRestatedPresenceBitsHasOrderRestatedDisplayPrice() {
        return ((orderRestatedPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Set when displayQty is present.
     *
     * @return bit 2 of {@link #orderRestatedPresenceBits()}
     */
    public boolean orderRestatedPresenceBitsHasDisplayQty() {
        return ((orderRestatedPresenceBits() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 3 through 7 of {@link #orderRestatedPresenceBits()}
     */
    public int orderRestatedPresenceBitsReserved() {
        return (int) ((orderRestatedPresenceBits() >>> 3) & 0x1FL);
    }

    /**
     * Transaction time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Exchange-assigned order identifier.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Client-specified order identifier that must increase with each new order.
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Enum RestatementReason.
     *
     * @return the value, or null when the protocol declares none for {@link #restatementReasonRaw()}
     */
    public RestatementReason restatementReason() {
        return RestatementReason.get(restatementReasonRaw());
    }

    /**
     * Enum RestatementReason.
     *
     * @return the value as it was sent
     */
    public byte restatementReasonRaw() {
        return buffer.getByte(offset + RESTATEMENT_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #orderRestatedRankPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedRankPrice() {
        return orderRestatedPresenceBitsHasOrderRestatedRankPrice();
    }

    /**
     * The rank price. Only present on re-priced orders.
     *
     * @return the raw integer, the value times ten to the power of ORDER_RESTATED_RANK_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasOrderRestatedRankPrice()} says it is not on the wire
     */
    public long orderRestatedRankPrice() {
        if (!hasOrderRestatedRankPrice()) {
            throw new IllegalStateException("Order Restated Rank Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + ORDER_RESTATED_RANK_PRICE_OFFSET);
    }

    /**
     * Gets whether {@link #orderRestatedDisplayPrice()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasOrderRestatedDisplayPrice() {
        return orderRestatedPresenceBitsHasOrderRestatedDisplayPrice();
    }

    /**
     * The display price, when different from rank price. Only present on re-priced orders.
     *
     * @return the raw integer, the value times ten to the power of ORDER_RESTATED_DISPLAY_PRICE_DECIMALS
     * @throws IllegalStateException when {@link #hasOrderRestatedDisplayPrice()} says it is not on the wire
     */
    public long orderRestatedDisplayPrice() {
        if (!hasOrderRestatedDisplayPrice()) {
            throw new IllegalStateException("Order Restated Display Price is not on the wire");
        }
        return Codec.getLongLE(buffer, offset + offsetOfOrderRestatedDisplayPrice());
    }

    private int offsetOfOrderRestatedDisplayPrice() {
        return 26 + (hasOrderRestatedRankPrice() ? 8 : 0);
    }

    /**
     * Gets whether {@link #displayQty()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasDisplayQty() {
        return orderRestatedPresenceBitsHasDisplayQty();
    }

    /**
     * The quantity of the displayed replenished reserve order. Only present on reserve orders.
     *
     * @return the value
     * @throws IllegalStateException when {@link #hasDisplayQty()} says it is not on the wire
     */
    public int displayQty() {
        if (!hasDisplayQty()) {
            throw new IllegalStateException("Display Qty is not on the wire");
        }
        return Codec.getIntLE(buffer, offset + offsetOfDisplayQty());
    }

    private int offsetOfDisplayQty() {
        return 26 + (hasOrderRestatedRankPrice() ? 8 : 0) + (hasOrderRestatedDisplayPrice() ? 8 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRestatedPresenceBits=").append(orderRestatedPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(orderId());
        builder.append(", clOrdId=").append(clOrdId());
        RestatementReason restatementReason = restatementReason();
        if (restatementReason == null) {
            builder.append(", restatementReason=").append(restatementReasonRaw());
        }
        else {
            builder.append(", restatementReason=").append(restatementReason.name());
        }
        if (hasOrderRestatedRankPrice()) {
            builder.append(", orderRestatedRankPrice=").append(orderRestatedRankPrice());
        }
        if (hasOrderRestatedDisplayPrice()) {
            builder.append(", orderRestatedDisplayPrice=").append(orderRestatedDisplayPrice());
        }
        if (hasDisplayQty()) {
            builder.append(", displayQty=").append(displayQty());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
