package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * Indicate if it is a system priced leg, ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsSystemPricedLeg {

    /**
     * Leg Is
     */
    YES('Y'),

    /**
     * Settle Price Is Not Official
     */
    NO('N');

    private static final IsSystemPricedLeg[] BY_WIRE = new IsSystemPricedLeg[256];

    static {
        for (IsSystemPricedLeg value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsSystemPricedLeg(char wire) {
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
    public static IsSystemPricedLeg get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
