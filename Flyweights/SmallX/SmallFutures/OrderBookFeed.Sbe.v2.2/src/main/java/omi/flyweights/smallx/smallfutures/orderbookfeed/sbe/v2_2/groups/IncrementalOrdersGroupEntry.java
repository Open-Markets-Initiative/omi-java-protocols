package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.OrderUpdateAction;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.Side;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Orders Group.
 *
 * <p>
 * NoOrders
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalOrdersGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #orderUpdateAction()} starts, from the entry's start.
     */
    public static final int ORDER_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 1;

    /**
     * Where {@link #tradeIdOptional()} starts, from the entry's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 9;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Where {@link #priceOptional()} starts, from the entry's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 18;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 7;

    /**
     * Where {@link #size()} starts, from the entry's start.
     */
    public static final int SIZE_OFFSET = 26;

    /**
     * The decimal places of {@link #size()}: its raw integer is the value times ten to this power.
     */
    public static final int SIZE_DECIMALS = 0;

    /**
     * Where {@link #orderPriorityOptional()} starts, from the entry's start.
     */
    public static final int ORDER_PRIORITY_OPTIONAL_OFFSET = 34;

    /**
     * Where {@link #orderAttributes()} starts, from the entry's start.
     */
    public static final int ORDER_ATTRIBUTES_OFFSET = 42;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalOrdersGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Order update action
     *
     * @return the value, or null when the protocol declares none for {@link #orderUpdateActionRaw()}
     */
    public OrderUpdateAction orderUpdateAction() {
        return OrderUpdateAction.get(orderUpdateActionRaw());
    }

    /**
     * Order update action
     *
     * @return the value as it was sent
     */
    public char orderUpdateActionRaw() {
        return (char) (buffer.getByte(offset + ORDER_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Unique numeric order identifier. Order id here is the same as reported in FIX protocol
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Id of the trade if this order update is caused by a trade
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET);
    }

    /**
     * Order side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Order side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order price. For modified order represents a price after modification
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * Trade quantity, or the order quantity in order book messages
     *
     * @return the raw integer, the value times ten to the power of SIZE_DECIMALS
     */
    public long size() {
        return Codec.getLongLE(buffer, offset + SIZE_OFFSET);
    }

    /**
     * Order priority assigned to all orders in a book. This field can be used to compare order priority in a queue across all orders on the same price level: an order with lower field value has higher priority. Implied orders have maximum value of order priority (0x7fffffffffffffff) so that they always have less priority than any direct order
     *
     * @return the value
     */
    public long orderPriorityOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_PRIORITY_OPTIONAL_OFFSET);
    }

    /**
     * Bit set of order attribute flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderAttributes() {
        return Codec.getShortLE(buffer, offset + ORDER_ATTRIBUTES_OFFSET);
    }

    /**
     * Implied order
     *
     * @return bit 0 of {@link #orderAttributes()}
     */
    public boolean orderAttributesImplied() {
        return (orderAttributes() & 1L) != 0L;
    }

    /**
     * 15 reserved bits
     *
     * @return bits 1 through 15 of {@link #orderAttributes()}
     */
    public int orderAttributesReserved2To() {
        return (int) ((orderAttributes() >>> 1) & 0x7FFFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        OrderUpdateAction orderUpdateAction = orderUpdateAction();
        if (orderUpdateAction == null) {
            builder.append("orderUpdateAction=").append(orderUpdateActionRaw());
        }
        else {
            builder.append("orderUpdateAction=").append(orderUpdateAction.name());
        }
        builder.append(", orderId=").append(orderId());
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", size=").append(size());
        builder.append(", orderPriorityOptional=").append(orderPriorityOptional());
        builder.append(", orderAttributes=").append(orderAttributes());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
