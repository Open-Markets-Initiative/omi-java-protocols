package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * The reason for this Order Restated message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Iceberg Order Reload
     */
    ICEBERG_ORDER_RELOAD('r'),

    /**
     * Would Have Self Traded
     */
    WOULD_HAVE_SELF_TRADED('W'),

    /**
     * Replaced By Another Port Ie Purge Amend Port
     */
    REPLACED_BY_ANOTHER_PORT_IE_PURGE_AMEND_PORT('R');

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestatementReason(char wire) {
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
    public static RestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
