package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

/**
 * Off-hours indicator. Used by the derivatives market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OffHours {

    /**
     * Normal Hours
     */
    NORMAL_HOURS((short) 0),

    /**
     * Off Hour Orders
     */
    OFF_HOUR_ORDERS((short) 1);

    private static final OffHours[] BY_WIRE = new OffHours[256];

    static {
        for (OffHours value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OffHours(short wire) {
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
    public static OffHours get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
