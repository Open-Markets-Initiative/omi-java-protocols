package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums;

/**
 * Minimum Price Variation for this option:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MinimumPriceVariation {

    /**
     * penny Everywhere
     */
    PENNY_EVERYWHERE('E'),

    /**
     * Scaled
     */
    SCALED('S'),

    /**
     * Penny Pilot
     */
    PENNY_PILOT('P');

    private static final MinimumPriceVariation[] BY_WIRE = new MinimumPriceVariation[256];

    static {
        for (MinimumPriceVariation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MinimumPriceVariation(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MinimumPriceVariation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
