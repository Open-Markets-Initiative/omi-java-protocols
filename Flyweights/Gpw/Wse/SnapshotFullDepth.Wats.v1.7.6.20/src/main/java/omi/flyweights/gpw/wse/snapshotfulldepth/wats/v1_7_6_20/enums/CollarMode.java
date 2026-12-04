package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Collar mode (trade price collar or order price collar)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CollarMode {

    /**
     * Trade price collar
     */
    TRADE_PRICE_COLLAR((short) 1),

    /**
     * Order price collar
     */
    ORDER_PRICE_COLLAR((short) 2);

    private static final CollarMode[] BY_WIRE = new CollarMode[256];

    static {
        for (CollarMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CollarMode(short wire) {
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
    public static CollarMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
