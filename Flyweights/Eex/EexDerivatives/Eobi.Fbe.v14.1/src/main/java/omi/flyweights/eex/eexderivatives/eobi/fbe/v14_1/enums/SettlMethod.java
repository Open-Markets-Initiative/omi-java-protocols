package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the SettlMethod values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlMethod {

    /**
     * Cash
     */
    CASH((short) 0),

    /**
     * Physical
     */
    PHYSICAL((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SettlMethod[] BY_WIRE = new SettlMethod[256];

    static {
        for (SettlMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SettlMethod(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SettlMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
