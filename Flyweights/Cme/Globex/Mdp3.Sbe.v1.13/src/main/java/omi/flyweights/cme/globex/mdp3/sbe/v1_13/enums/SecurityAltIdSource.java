package omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums;

/**
 * Identifies class or source of the SecurityAltID (455) value
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityAltIdSource {

    /**
     * Identifies class or source of the SecurityAltID (455) value
     */
    NO_VALUE((short) 255),

    /**
     * CUSIP (9 char)
     */
    CUSIP((short) 1),

    /**
     * ISIN (12 char)
     */
    ISIN((short) 4);

    private static final SecurityAltIdSource[] BY_WIRE = new SecurityAltIdSource[256];

    static {
        for (SecurityAltIdSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityAltIdSource(short wire) {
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
    public static SecurityAltIdSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
