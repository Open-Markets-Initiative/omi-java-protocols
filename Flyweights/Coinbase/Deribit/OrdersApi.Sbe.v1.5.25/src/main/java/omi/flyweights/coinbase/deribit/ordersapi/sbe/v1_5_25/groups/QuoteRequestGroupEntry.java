package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Request Group.
 *
 * <p>
 * quotes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteRequestGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #bidPriceOptional()} starts, from the entry's start.
     */
    public static final int BID_PRICE_OPTIONAL_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #askPriceOptional()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_OPTIONAL_OFFSET = 16;

    /**
     * The decimal places of {@link #askPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #bidQtyMantissa()} starts, from the entry's start.
     */
    public static final int BID_QTY_MANTISSA_OFFSET = 24;

    /**
     * Where {@link #bidQtyExponent()} starts, from the entry's start.
     */
    public static final int BID_QTY_EXPONENT_OFFSET = 32;

    /**
     * Where {@link #askQtyMantissa()} starts, from the entry's start.
     */
    public static final int ASK_QTY_MANTISSA_OFFSET = 33;

    /**
     * Where {@link #askQtyExponent()} starts, from the entry's start.
     */
    public static final int ASK_QTY_EXPONENT_OFFSET = 41;

    /**
     * Where {@link #bidFlags()} starts, from the entry's start.
     */
    public static final int BID_FLAGS_OFFSET = 42;

    /**
     * Where {@link #askFlags()} starts, from the entry's start.
     */
    public static final int ASK_FLAGS_OFFSET = 44;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteRequestGroupEntry() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * bidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_OPTIONAL_DECIMALS
     */
    public long bidPriceOptional() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * askPrice
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_OPTIONAL_DECIMALS
     */
    public long askPriceOptional() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long bidQtyMantissa() {
        return Codec.getLongLE(buffer, offset + BID_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte bidQtyExponent() {
        return buffer.getByte(offset + BID_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long askQtyMantissa() {
        return Codec.getLongLE(buffer, offset + ASK_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte askQtyExponent() {
        return buffer.getByte(offset + ASK_QTY_EXPONENT_OFFSET);
    }

    /**
     * OrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short bidFlags() {
        return Codec.getShortLE(buffer, offset + BID_FLAGS_OFFSET);
    }

    /**
     * cancelOnDisconnect
     *
     * @return bit 0 of {@link #bidFlags()}
     */
    public boolean bidFlagsCancelOnDisconnect() {
        return (bidFlags() & 1L) != 0L;
    }

    /**
     * postOnly
     *
     * @return bit 1 of {@link #bidFlags()}
     */
    public boolean bidFlagsPostOnly() {
        return ((bidFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * postOnlyReject
     *
     * @return bit 2 of {@link #bidFlags()}
     */
    public boolean bidFlagsPostOnlyReject() {
        return ((bidFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * marketLimit
     *
     * @return bit 3 of {@link #bidFlags()}
     */
    public boolean bidFlagsMarketLimit() {
        return ((bidFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * mmp
     *
     * @return bit 4 of {@link #bidFlags()}
     */
    public boolean bidFlagsMmp() {
        return ((bidFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * resetMmp
     *
     * @return bit 5 of {@link #bidFlags()}
     */
    public boolean bidFlagsResetMmp() {
        return ((bidFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * 10 reserved bits
     *
     * @return bits 6 through 15 of {@link #bidFlags()}
     */
    public int bidFlagsReserved7To() {
        return (int) ((bidFlags() >>> 6) & 0x3FFL);
    }

    /**
     * OrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short askFlags() {
        return Codec.getShortLE(buffer, offset + ASK_FLAGS_OFFSET);
    }

    /**
     * cancelOnDisconnect
     *
     * @return bit 0 of {@link #askFlags()}
     */
    public boolean askFlagsCancelOnDisconnect() {
        return (askFlags() & 1L) != 0L;
    }

    /**
     * postOnly
     *
     * @return bit 1 of {@link #askFlags()}
     */
    public boolean askFlagsPostOnly() {
        return ((askFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * postOnlyReject
     *
     * @return bit 2 of {@link #askFlags()}
     */
    public boolean askFlagsPostOnlyReject() {
        return ((askFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * marketLimit
     *
     * @return bit 3 of {@link #askFlags()}
     */
    public boolean askFlagsMarketLimit() {
        return ((askFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * mmp
     *
     * @return bit 4 of {@link #askFlags()}
     */
    public boolean askFlagsMmp() {
        return ((askFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * resetMmp
     *
     * @return bit 5 of {@link #askFlags()}
     */
    public boolean askFlagsResetMmp() {
        return ((askFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * 10 reserved bits
     *
     * @return bits 6 through 15 of {@link #askFlags()}
     */
    public int askFlagsReserved7To() {
        return (int) ((askFlags() >>> 6) & 0x3FFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", bidPriceOptional=").append(bidPriceOptional());
        builder.append(", askPriceOptional=").append(askPriceOptional());
        builder.append(", bidQtyMantissa=").append(bidQtyMantissa());
        builder.append(", bidQtyExponent=").append(bidQtyExponent());
        builder.append(", askQtyMantissa=").append(askQtyMantissa());
        builder.append(", askQtyExponent=").append(askQtyExponent());
        builder.append(", bidFlags=").append(bidFlags());
        builder.append(", askFlags=").append(askFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
