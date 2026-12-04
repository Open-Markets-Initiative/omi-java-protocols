package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Foreign ownership restriction. Incorporated outside country.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ForeignOwnershipRestriction {

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No
     */
    NO((short) 2);

    private static final ForeignOwnershipRestriction[] BY_WIRE = new ForeignOwnershipRestriction[256];

    static {
        for (ForeignOwnershipRestriction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ForeignOwnershipRestriction(short wire) {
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
    public static ForeignOwnershipRestriction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
