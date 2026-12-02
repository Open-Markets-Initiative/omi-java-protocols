package omi.flyweights.eurex.t7.eti.fbe.v14_0.enums;

/**
 * Defines the SettlMethod values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlMethod {

    /**
     * Cash Settlement
     */
    CASH_SETTLEMENT('C'),

    /**
     * Physical Settlement
     */
    PHYSICAL_SETTLEMENT('P');

    private static final SettlMethod[] BY_WIRE = new SettlMethod[256];

    static {
        for (SettlMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlMethod(char wire) {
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
    public static SettlMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
