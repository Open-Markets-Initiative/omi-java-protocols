package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.enums;

/**
 * AllowISOOrders
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllowIsoOrders {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final AllowIsoOrders[] BY_WIRE = new AllowIsoOrders[256];

    static {
        for (AllowIsoOrders value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AllowIsoOrders(short wire) {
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
    public static AllowIsoOrders get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
