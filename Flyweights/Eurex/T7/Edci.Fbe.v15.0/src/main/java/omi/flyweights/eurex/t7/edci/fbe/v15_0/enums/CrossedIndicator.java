package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the CrossedIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CrossedIndicator {

    /**
     * No crossing (Order not subject to crossing)
     */
    NO_CROSSING((short) 0),

    /**
     * Cross rejected (Order subject to crossing and match prevented)
     */
    CROSS_REJECTED((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final CrossedIndicator[] BY_WIRE = new CrossedIndicator[256];

    static {
        for (CrossedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CrossedIndicator(short wire) {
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
    public static CrossedIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
