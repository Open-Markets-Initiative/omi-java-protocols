package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums.LegBuySell;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Strategy Standing Data Group.
 *
 * <p>
 * StrategyStandingDatarep1
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StrategyStandingDataGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #legSymbolIndex()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 4;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 12;

    /**
     * Where {@link #legBuySell()} starts, from the entry's start.
     */
    public static final int LEG_BUY_SELL_OFFSET = 16;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StrategyStandingDataGroupEntry() {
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
     * legSymbolIndex
     *
     * @return the value
     */
    public long legSymbolIndex() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legPrice
     *
     * @return the value
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * legRatio
     *
     * @return the value
     */
    public long legRatio() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legBuySell
     *
     * @return the value, or null when the protocol declares none for {@link #legBuySellRaw()}
     */
    public LegBuySell legBuySell() {
        return LegBuySell.get(legBuySellRaw());
    }

    /**
     * legBuySell
     *
     * @return the value as it was sent
     */
    public char legBuySellRaw() {
        return (char) (buffer.getByte(offset + LEG_BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolIndex=").append(legSymbolIndex());
        builder.append(", legPrice=").append(legPrice());
        builder.append(", legRatio=").append(legRatio());
        LegBuySell legBuySell = legBuySell();
        if (legBuySell == null) {
            builder.append(", legBuySell=").append(legBuySellRaw());
        }
        else {
            builder.append(", legBuySell=").append(legBuySell.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
