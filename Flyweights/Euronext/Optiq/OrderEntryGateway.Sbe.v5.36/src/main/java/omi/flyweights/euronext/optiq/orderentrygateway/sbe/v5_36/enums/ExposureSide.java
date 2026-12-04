package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums;

/**
 * exposureSide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExposureSide {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * exposureSide
     */
    NO_VALUE((short) 255);

    private static final ExposureSide[] BY_WIRE = new ExposureSide[256];

    static {
        for (ExposureSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExposureSide(short wire) {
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
    public static ExposureSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
