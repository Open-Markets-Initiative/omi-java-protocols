package omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums;

/**
 * Capacity of the buy side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySideCapacity {

    /**
     * Principal
     */
    PRINCIPAL((short) 2),

    /**
     * Agency
     */
    AGENCY((short) 3);

    private static final BuySideCapacity[] BY_WIRE = new BuySideCapacity[256];

    static {
        for (BuySideCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BuySideCapacity(short wire) {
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
    public static BuySideCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
