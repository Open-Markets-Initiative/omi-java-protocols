package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Identifies the type of cross being printed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Contingent
     */
    CONTINGENT('C'),

    /**
     * Derivative
     */
    DERIVATIVE('D'),

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Net Asset Value Nav
     */
    NET_ASSET_VALUE_NAV('N'),

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Vwap
     */
    VWAP('V');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
