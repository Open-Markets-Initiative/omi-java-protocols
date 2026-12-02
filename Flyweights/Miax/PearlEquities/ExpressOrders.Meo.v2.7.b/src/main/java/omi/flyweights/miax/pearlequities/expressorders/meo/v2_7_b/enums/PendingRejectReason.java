package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Pending replace reject reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PendingRejectReason {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Rejected By Primary Listing Market
     */
    REJECTED_BY_PRIMARY_LISTING_MARKET('X');

    private static final PendingRejectReason[] BY_WIRE = new PendingRejectReason[256];

    static {
        for (PendingRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PendingRejectReason(char wire) {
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
    public static PendingRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
