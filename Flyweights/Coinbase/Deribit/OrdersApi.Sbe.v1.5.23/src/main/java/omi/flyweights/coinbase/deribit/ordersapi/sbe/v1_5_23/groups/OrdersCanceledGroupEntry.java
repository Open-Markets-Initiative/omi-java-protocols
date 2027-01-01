package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.CancelReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Orders Canceled Group.
 *
 * <p>
 * orders
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrdersCanceledGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 35;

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
     * Where {@link #mantissa()} starts, from the entry's start.
     */
    public static final int MANTISSA_OFFSET = 24;

    /**
     * Where {@link #exponent()} starts, from the entry's start.
     */
    public static final int EXPONENT_OFFSET = 32;

    /**
     * Where {@link #cancelReason()} starts, from the entry's start.
     */
    public static final int CANCEL_REASON_OFFSET = 33;

    /**
     * Where {@link #flagsCancelFlags()} starts, from the entry's start.
     */
    public static final int FLAGS_CANCEL_FLAGS_OFFSET = 34;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrdersCanceledGroupEntry() {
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
     * mantissa
     *
     * @return the value
     */
    public long mantissa() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte exponent() {
        return buffer.getByte(offset + EXPONENT_OFFSET);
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
     * CancelFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flagsCancelFlags() {
        return buffer.getByte(offset + FLAGS_CANCEL_FLAGS_OFFSET);
    }

    /**
     * isQuote
     *
     * @return bit 0 of {@link #flagsCancelFlags()}
     */
    public boolean flagsCancelFlagsIsQuote() {
        return (flagsCancelFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #flagsCancelFlags()}
     */
    public int flagsCancelFlagsReserved2To() {
        return (int) ((flagsCancelFlags() >>> 1) & 0x7FL);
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
        builder.append(", mantissa=").append(mantissa());
        builder.append(", exponent=").append(exponent());
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        builder.append(", flagsCancelFlags=").append(flagsCancelFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
