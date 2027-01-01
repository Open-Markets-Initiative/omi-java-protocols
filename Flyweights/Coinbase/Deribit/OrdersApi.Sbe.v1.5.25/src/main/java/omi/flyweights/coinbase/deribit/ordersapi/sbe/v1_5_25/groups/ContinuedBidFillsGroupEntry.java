package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Continued Bid Fills Group.
 *
 * <p>
 * bidFills
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ContinuedBidFillsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #matchId()} starts, from the entry's start.
     */
    public static final int MATCH_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #fillPrice()} starts, from the entry's start.
     */
    public static final int FILL_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #mantissa()} starts, from the entry's start.
     */
    public static final int MANTISSA_OFFSET = 32;

    /**
     * Where {@link #exponent()} starts, from the entry's start.
     */
    public static final int EXPONENT_OFFSET = 40;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ContinuedBidFillsGroupEntry() {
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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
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
     * fillPrice
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public long fillPrice() {
        return Codec.getLongLE(buffer, offset + FILL_PRICE_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("matchId=").append(matchId());
        builder.append(", orderId=").append(orderId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", exponent=").append(exponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
