package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.CancelReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.Side;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.Status;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Orders Placed Group.
 *
 * <p>
 * orders
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrdersPlacedGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #clientOrderId()} starts, from the entry's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #quantityMantissa()} starts, from the entry's start.
     */
    public static final int QUANTITY_MANTISSA_OFFSET = 32;

    /**
     * Where {@link #quantityExponent()} starts, from the entry's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 40;

    /**
     * Where {@link #totalFilledMantissa()} starts, from the entry's start.
     */
    public static final int TOTAL_FILLED_MANTISSA_OFFSET = 41;

    /**
     * Where {@link #totalFilledExponent()} starts, from the entry's start.
     */
    public static final int TOTAL_FILLED_EXPONENT_OFFSET = 49;

    /**
     * Where {@link #visibleQtyMantissa()} starts, from the entry's start.
     */
    public static final int VISIBLE_QTY_MANTISSA_OFFSET = 50;

    /**
     * Where {@link #visibleQtyExponent()} starts, from the entry's start.
     */
    public static final int VISIBLE_QTY_EXPONENT_OFFSET = 58;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 59;

    /**
     * Where {@link #status()} starts, from the entry's start.
     */
    public static final int STATUS_OFFSET = 60;

    /**
     * Where {@link #cancelReason()} starts, from the entry's start.
     */
    public static final int CANCEL_REASON_OFFSET = 61;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrdersPlacedGroupEntry() {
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
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * orderId
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long quantityMantissa() {
        return Codec.getLongLE(buffer, offset + QUANTITY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long totalFilledMantissa() {
        return Codec.getLongLE(buffer, offset + TOTAL_FILLED_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte totalFilledExponent() {
        return buffer.getByte(offset + TOTAL_FILLED_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long visibleQtyMantissa() {
        return Codec.getLongLE(buffer, offset + VISIBLE_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte visibleQtyExponent() {
        return buffer.getByte(offset + VISIBLE_QTY_EXPONENT_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte statusRaw() {
        return buffer.getByte(offset + STATUS_OFFSET);
    }

    /**
     * cancelReason
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * cancelReason
     *
     * @return the value as it was sent
     */
    public byte cancelReasonRaw() {
        return buffer.getByte(offset + CANCEL_REASON_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", quantityMantissa=").append(quantityMantissa());
        builder.append(", quantityExponent=").append(quantityExponent());
        builder.append(", totalFilledMantissa=").append(totalFilledMantissa());
        builder.append(", totalFilledExponent=").append(totalFilledExponent());
        builder.append(", visibleQtyMantissa=").append(visibleQtyMantissa());
        builder.append(", visibleQtyExponent=").append(visibleQtyExponent());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
