package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the TradeAtCloseOptIn values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeAtCloseOptIn {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradeAtCloseOptIn[] BY_WIRE = new TradeAtCloseOptIn[256];

    static {
        for (TradeAtCloseOptIn value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeAtCloseOptIn(short wire) {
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
    public static TradeAtCloseOptIn get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
