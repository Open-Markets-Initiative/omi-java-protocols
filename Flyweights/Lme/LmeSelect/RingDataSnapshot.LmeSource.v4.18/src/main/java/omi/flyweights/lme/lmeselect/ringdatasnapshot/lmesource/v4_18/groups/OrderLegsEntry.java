package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.LegBuySell;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Legs.
 *
 * <p>
 * One strategy leg record of a market data order, counted by RecordCount rather than by StrategyLegCount: the specification's length formula gives the repeat as the value of RecordCount, StrategyLegCount being the number of legs present in the strategy
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #legBuySell()} starts, from the entry's start.
     */
    public static final int LEG_BUY_SELL_OFFSET = 0;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 1;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 6;

    /**
     * Where {@link #legVolume()} starts, from the entry's start.
     */
    public static final int LEG_VOLUME_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderLegsEntry() {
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
     * Leg direction.
     *
     * @return the value, or null when the protocol declares none for {@link #legBuySellRaw()}
     */
    public LegBuySell legBuySell() {
        return LegBuySell.get(legBuySellRaw());
    }

    /**
     * Leg direction.
     *
     * @return the value as it was sent
     */
    public char legBuySellRaw() {
        return (char) (buffer.getByte(offset + LEG_BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Price allocated to this leg of the strategy, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * Quantity allocated to this leg of the strategy.
     *
     * @return the value
     */
    public long legVolume() {
        return Codec.getIntLE(buffer, offset + LEG_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LegBuySell legBuySell = legBuySell();
        if (legBuySell == null) {
            builder.append("legBuySell=").append(legBuySellRaw());
        }
        else {
            builder.append("legBuySell=").append(legBuySell.name());
        }
        builder.append(", legPrice=").append(legPrice());
        builder.append(", legVolume=").append(legVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
