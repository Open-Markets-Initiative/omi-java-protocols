package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_13.enums;

/**
 * Status of index. 1 = Active (loaded and a business day), 2 = Inactive (loaded and not a business day), 3 = Deleted (no longer distributed; removed from the feed after 30 days).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Active - loaded and a business day
     */
    ACTIVE((short) 1),

    /**
     * Inactive - loaded and not a business day
     */
    INACTIVE((short) 2),

    /**
     * Deleted - no longer distributed; removed from the feed after 30 days
     */
    DELETED((short) 3);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Status(short wire) {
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
    public static Status get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
