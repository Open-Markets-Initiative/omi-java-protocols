package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums.OrderUpdateAction;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Incremental Refresh Book Order Id Group.
 *
 * <p>
 * Number of OrderID entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IncrementalRefreshBookOrderIdGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #mdOrderPriorityOptional()} starts, from the entry's start.
     */
    public static final int MD_ORDER_PRIORITY_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #mdDisplayQtyOptional()} starts, from the entry's start.
     */
    public static final int MD_DISPLAY_QTY_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #referenceId()} starts, from the entry's start.
     */
    public static final int REFERENCE_ID_OFFSET = 20;

    /**
     * Where {@link #orderUpdateAction()} starts, from the entry's start.
     */
    public static final int ORDER_UPDATE_ACTION_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IncrementalRefreshBookOrderIdGroupEntry() {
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
     * Unique Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order priority for execution on the order book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdOrderPriorityOptional() {
        return Codec.getLongLE(buffer, offset + MD_ORDER_PRIORITY_OPTIONAL_OFFSET);
    }

    /**
     * Visible qty of order
     *
     * @return the value
     */
    public int mdDisplayQtyOptional() {
        return Codec.getIntLE(buffer, offset + MD_DISPLAY_QTY_OPTIONAL_OFFSET);
    }

    /**
     * Reference to corresponding Price and Security ID, sequence of MD entry in the message
     *
     * @return the value
     */
    public short referenceId() {
        return (short) (buffer.getByte(offset + REFERENCE_ID_OFFSET) & 0xFF);
    }

    /**
     * Order book update action to be applied to the order referenced by OrderID
     *
     * @return the value, or null when the protocol declares none for {@link #orderUpdateActionRaw()}
     */
    public OrderUpdateAction orderUpdateAction() {
        return OrderUpdateAction.get(orderUpdateActionRaw());
    }

    /**
     * Order book update action to be applied to the order referenced by OrderID
     *
     * @return the value as it was sent
     */
    public short orderUpdateActionRaw() {
        return (short) (buffer.getByte(offset + ORDER_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", mdOrderPriorityOptional=").append(Long.toUnsignedString(mdOrderPriorityOptional()));
        builder.append(", mdDisplayQtyOptional=").append(mdDisplayQtyOptional());
        builder.append(", referenceId=").append(referenceId());
        OrderUpdateAction orderUpdateAction = orderUpdateAction();
        if (orderUpdateAction == null) {
            builder.append(", orderUpdateAction=").append(orderUpdateActionRaw());
        }
        else {
            builder.append(", orderUpdateAction=").append(orderUpdateAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
