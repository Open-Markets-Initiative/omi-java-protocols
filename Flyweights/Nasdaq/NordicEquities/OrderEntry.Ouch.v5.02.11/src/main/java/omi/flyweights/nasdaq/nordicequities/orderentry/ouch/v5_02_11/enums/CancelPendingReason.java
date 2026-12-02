package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Reason the order was pended
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelPendingReason {

    /**
     * Cancel Pending Completion Of Auction On Demand
     */
    CANCEL_PENDING_COMPLETION_OF_AUCTION_ON_DEMAND('A'),

    /**
     * System Processing
     */
    SYSTEM_PROCESSING('S');

    private static final CancelPendingReason[] BY_WIRE = new CancelPendingReason[256];

    static {
        for (CancelPendingReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelPendingReason(char wire) {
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
    public static CancelPendingReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
