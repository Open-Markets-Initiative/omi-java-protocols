package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.Side;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Filled Fills Group.
 *
 * <p>
 * fills
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderFilledFillsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 60;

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
     * Where {@link #matchId()} starts, from the entry's start.
     */
    public static final int MATCH_ID_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #fillQtyMantissa()} starts, from the entry's start.
     */
    public static final int FILL_QTY_MANTISSA_OFFSET = 40;

    /**
     * Where {@link #fillQtyExponent()} starts, from the entry's start.
     */
    public static final int FILL_QTY_EXPONENT_OFFSET = 48;

    /**
     * Where {@link #totalFilledMantissa()} starts, from the entry's start.
     */
    public static final int TOTAL_FILLED_MANTISSA_OFFSET = 49;

    /**
     * Where {@link #totalFilledExponent()} starts, from the entry's start.
     */
    public static final int TOTAL_FILLED_EXPONENT_OFFSET = 57;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 58;

    /**
     * Where {@link #flagsFillFlags()} starts, from the entry's start.
     */
    public static final int FLAGS_FILL_FLAGS_OFFSET = 59;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderFilledFillsGroupEntry() {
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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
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
    public long fillQtyMantissa() {
        return Codec.getLongLE(buffer, offset + FILL_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte fillQtyExponent() {
        return buffer.getByte(offset + FILL_QTY_EXPONENT_OFFSET);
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
     * FillFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flagsFillFlags() {
        return buffer.getByte(offset + FLAGS_FILL_FLAGS_OFFSET);
    }

    /**
     * isQuote
     *
     * @return bit 0 of {@link #flagsFillFlags()}
     */
    public boolean flagsFillFlagsIsQuote() {
        return (flagsFillFlags() & 1L) != 0L;
    }

    /**
     * isFullyFilled
     *
     * @return bit 1 of {@link #flagsFillFlags()}
     */
    public boolean flagsFillFlagsIsFullyFilled() {
        return ((flagsFillFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * isLiquidation
     *
     * @return bit 2 of {@link #flagsFillFlags()}
     */
    public boolean flagsFillFlagsIsLiquidation() {
        return ((flagsFillFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #flagsFillFlags()}
     */
    public int flagsFillFlagsReserved4To() {
        return (int) ((flagsFillFlags() >>> 3) & 0x1FL);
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
        builder.append(", matchId=").append(matchId());
        builder.append(", price=").append(price());
        builder.append(", fillQtyMantissa=").append(fillQtyMantissa());
        builder.append(", fillQtyExponent=").append(fillQtyExponent());
        builder.append(", totalFilledMantissa=").append(totalFilledMantissa());
        builder.append(", totalFilledExponent=").append(totalFilledExponent());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", flagsFillFlags=").append(flagsFillFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
