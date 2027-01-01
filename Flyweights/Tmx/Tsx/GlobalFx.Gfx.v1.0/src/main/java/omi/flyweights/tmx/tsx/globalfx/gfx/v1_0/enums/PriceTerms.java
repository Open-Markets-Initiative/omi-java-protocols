package omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.enums;

/**
 * Which currency the Tier Size is in and which way the prices are quoted. The section 3.3 example leaves it zero in every tier, though section 3 states only D and I
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceTerms {

    /**
     * Tier Size is in Currency 1 and prices are in units of Currency 2 per Currency 1
     */
    DIRECT_TERMS('D'),

    /**
     * Tier Size is in Currency 2 and prices are in units of Currency 1 per Currency 2
     */
    INVERTED_TERMS('I');

    private static final PriceTerms[] BY_WIRE = new PriceTerms[256];

    static {
        for (PriceTerms value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceTerms(char wire) {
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
    public static PriceTerms get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
