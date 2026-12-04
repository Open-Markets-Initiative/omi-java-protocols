package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates whether order entry is allowed or forbidden
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderEntryRejection {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Order Entry Allowed
     */
    ORDER_ENTRY_ALLOWED('N'),

    /**
     * Order Entry Forbidden
     */
    ORDER_ENTRY_FORBIDDEN('Y');

    private static final OrderEntryRejection[] BY_WIRE = new OrderEntryRejection[256];

    static {
        for (OrderEntryRejection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderEntryRejection(char wire) {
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
    public static OrderEntryRejection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
