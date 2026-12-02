package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * rfqFuturesAllowed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqFuturesAllowed {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * rfqFuturesAllowed
     */
    NO_VALUE((short) 255);

    private static final RfqFuturesAllowed[] BY_WIRE = new RfqFuturesAllowed[256];

    static {
        for (RfqFuturesAllowed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqFuturesAllowed(short wire) {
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
    public static RfqFuturesAllowed get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
