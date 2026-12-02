package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums;

/**
 * Boolean: flags a managed order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ManagedOrder {

    /**
     * Boolean: flags a managed order
     */
    NO_VALUE((short) 255),

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final ManagedOrder[] BY_WIRE = new ManagedOrder[256];

    static {
        for (ManagedOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ManagedOrder(short wire) {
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
    public static ManagedOrder get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
