package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the SoldOutIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SoldOutIndicator {

    /**
     * Revert Sold-out
     */
    REVERT_SOLD_OUT((short) 0),

    /**
     * Sold-out
     */
    SOLD_OUT((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SoldOutIndicator[] BY_WIRE = new SoldOutIndicator[256];

    static {
        for (SoldOutIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SoldOutIndicator(short wire) {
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
    public static SoldOutIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
