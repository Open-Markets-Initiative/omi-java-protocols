package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * This field identifies which vendor this mapping applies to:
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Vendor {

    /**
     * Comstock
     */
    COMSTOCK((short) 0),

    /**
     * Bloomberg
     */
    BLOOMBERG((short) 1);

    private static final Vendor[] BY_WIRE = new Vendor[256];

    static {
        for (Vendor value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Vendor(short wire) {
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
    public static Vendor get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
