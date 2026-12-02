package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * bypassMQR
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BypassMqr {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * bypassMQR
     */
    NO_VALUE((short) 255);

    private static final BypassMqr[] BY_WIRE = new BypassMqr[256];

    static {
        for (BypassMqr value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BypassMqr(short wire) {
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
    public static BypassMqr get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
