package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Capacity in which the order is submitted
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Capacity {

    /**
     * Principal
     */
    PRINCIPAL((short) 2),

    /**
     * Agency
     */
    AGENCY((short) 3);

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Capacity(short wire) {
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
    public static Capacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
