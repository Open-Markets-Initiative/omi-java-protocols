package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Define the treatment of the original order if a Modify Order request is rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelOrigOnReject {

    /**
     * Leave Original Order Alone
     */
    LEAVE_ORIGINAL_ORDER_ALONE('N'),

    /**
     * Cancel Original Order If Replacement Fails
     */
    CANCEL_ORIGINAL_ORDER_IF_REPLACEMENT_FAILS('Y'),

    /**
     * NULL (0x00), Apply Port Default
     */
    APPLY_PORT_DEFAULT('0');

    private static final CancelOrigOnReject[] BY_WIRE = new CancelOrigOnReject[256];

    static {
        for (CancelOrigOnReject value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelOrigOnReject(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelOrigOnReject get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
