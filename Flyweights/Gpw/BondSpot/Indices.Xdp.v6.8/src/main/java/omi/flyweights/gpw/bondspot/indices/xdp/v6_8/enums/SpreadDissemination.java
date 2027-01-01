package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Spread dissemination marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpreadDissemination {

    /**
     * Spread Indicators Are Published
     */
    SPREAD_INDICATORS_ARE_PUBLISHED('Y'),

    /**
     * Spread Indicators Are Not Published
     */
    SPREAD_INDICATORS_ARE_NOT_PUBLISHED('N');

    private static final SpreadDissemination[] BY_WIRE = new SpreadDissemination[256];

    static {
        for (SpreadDissemination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpreadDissemination(char wire) {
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
    public static SpreadDissemination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
