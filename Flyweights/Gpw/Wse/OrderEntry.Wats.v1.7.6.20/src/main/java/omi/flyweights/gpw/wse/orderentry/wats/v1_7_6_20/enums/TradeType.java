package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Type of trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Privately negotiated trade
     */
    PRIVATELY_NEGOTIATED_TRADE((short) 22),

    /**
     * Block trade
     */
    BLOCK_TRADE((short) 38);

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeType(short wire) {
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
    public static TradeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
