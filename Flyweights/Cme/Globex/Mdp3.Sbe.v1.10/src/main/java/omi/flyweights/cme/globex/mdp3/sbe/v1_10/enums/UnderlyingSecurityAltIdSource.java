package omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums;

/**
 * Identifies class or source of the UnderlyingSecurityAltID (458) value
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingSecurityAltIdSource {

    /**
     * Identifies class or source of the UnderlyingSecurityAltID (458) value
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

    private static final UnderlyingSecurityAltIdSource[] BY_WIRE = new UnderlyingSecurityAltIdSource[256];

    static {
        for (UnderlyingSecurityAltIdSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UnderlyingSecurityAltIdSource(short wire) {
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
    public static UnderlyingSecurityAltIdSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
