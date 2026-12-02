package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.groups;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.types.Flyweight;

/**
 * One entry of Flex Leg Prices.
 *
 * <p>
 * Leg Definitions (1-10) of New Order (Long Form) and New Cross Order: Leg Prices on Flex instruments, to be used for Leg Deltas on the Delta-Adjusted At Close feature
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FlexLegPricesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #legPrices()} starts, from the entry's start.
     */
    public static final int LEG_PRICES_OFFSET = 0;

    /**
     * The decimal places of {@link #legPrices()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICES_DECIMALS = 6;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FlexLegPricesEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Price of the individual leg
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICES_DECIMALS
     */
    public long legPrices() {
        return Codec.getLongBE(buffer, offset + LEG_PRICES_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legPrices=").append(legPrices());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
