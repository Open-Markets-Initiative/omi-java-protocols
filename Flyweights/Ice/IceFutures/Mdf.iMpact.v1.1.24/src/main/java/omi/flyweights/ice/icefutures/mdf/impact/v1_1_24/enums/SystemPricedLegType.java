package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums;

/**
 * ‘C’ – System Priced Crack Spread Leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemPricedLegType {

    /**
     * System Priced Crack Spread Leg
     */
    SYSTEM_PRICED_CRACK_SPREAD_LEG('C'),

    /**
     * System Priced Leg
     */
    SYSTEM_PRICED_LEG('S');

    private static final SystemPricedLegType[] BY_WIRE = new SystemPricedLegType[256];

    static {
        for (SystemPricedLegType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SystemPricedLegType(char wire) {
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
    public static SystemPricedLegType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
