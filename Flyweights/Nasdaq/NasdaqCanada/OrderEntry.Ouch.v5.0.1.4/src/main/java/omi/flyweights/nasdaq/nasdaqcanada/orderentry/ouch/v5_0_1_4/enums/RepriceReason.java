package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Populated with a reason code if the order is repriced
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepriceReason {

    /**
     * Repriced to prevent trade
     */
    REPRICED_TO_PREVENT_TRADE((short) 1),

    /**
     * Repriced to prevent lock
     */
    REPRICED_TO_PREVENT_LOCK((short) 2),

    /**
     * Repriced to prevent cross
     */
    REPRICED_TO_PREVENT_CROSS((short) 3),

    /**
     * Repriced for Marketplace Thresholds
     */
    REPRICED_FOR_MARKETPLACE_THRESHOLDS((short) 4);

    private static final RepriceReason[] BY_WIRE = new RepriceReason[256];

    static {
        for (RepriceReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RepriceReason(short wire) {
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
    public static RepriceReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
