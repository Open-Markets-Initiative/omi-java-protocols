package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.enums;

/**
 * legSide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegSideOptional {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * legSide
     */
    NO_VALUE((short) 255);

    private static final LegSideOptional[] BY_WIRE = new LegSideOptional[256];

    static {
        for (LegSideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LegSideOptional(short wire) {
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
    public static LegSideOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
