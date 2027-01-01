package omi.flyweights.eurex.t7.xti.fbe.v13_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v13_0.enums.OrderEventReason;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Event Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderEventGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #orderEventPx()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #orderEventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_EVENT_PX_DECIMALS = 8;

    /**
     * Where {@link #orderEventQty()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_QTY_OFFSET = 8;

    /**
     * The decimal places of {@link #orderEventQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_EVENT_QTY_DECIMALS = 4;

    /**
     * Where {@link #orderEventMatchId()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_MATCH_ID_OFFSET = 16;

    /**
     * Where {@link #orderEventReason()} starts, from the entry's start.
     */
    public static final int ORDER_EVENT_REASON_OFFSET = 20;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderEventGrpCompEntry() {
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
     * Order Event Px
     *
     * @return the raw integer, the value times ten to the power of ORDER_EVENT_PX_DECIMALS
     */
    public long orderEventPx() {
        return Codec.getLongLE(buffer, offset + ORDER_EVENT_PX_OFFSET);
    }

    /**
     * Order Event Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_EVENT_QTY_DECIMALS
     */
    public long orderEventQty() {
        return Codec.getLongLE(buffer, offset + ORDER_EVENT_QTY_OFFSET);
    }

    /**
     * Order Event Match Id
     *
     * @return the value
     */
    public long orderEventMatchId() {
        return Codec.getIntLE(buffer, offset + ORDER_EVENT_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Event Reason
     *
     * @return the value, or null when the protocol declares none for {@link #orderEventReasonRaw()}
     */
    public OrderEventReason orderEventReason() {
        return OrderEventReason.get(orderEventReasonRaw());
    }

    /**
     * Order Event Reason
     *
     * @return the value as it was sent
     */
    public short orderEventReasonRaw() {
        return (short) (buffer.getByte(offset + ORDER_EVENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderEventPx=").append(orderEventPx());
        builder.append(", orderEventQty=").append(orderEventQty());
        builder.append(", orderEventMatchId=").append(orderEventMatchId());
        OrderEventReason orderEventReason = orderEventReason();
        if (orderEventReason == null) {
            builder.append(", orderEventReason=").append(orderEventReasonRaw());
        }
        else {
            builder.append(", orderEventReason=").append(orderEventReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
