package omi.flyweights.miax.pearlequities.expressorders.meo.v2_1_c.enums;

/**
 * Status for Pending Cancel Request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PendingCancelStatus {

    /**
     * Pending Cancellation is completed OR Pending State is Not Applicable
     */
    COMPLETED_OR_NOT_APPLICABLE(' '),

    /**
     * Pending Cancellation Request Is Rejected
     */
    PENDING_CANCELLATION_REQUEST_IS_REJECTED('X'),

    /**
     * Cancel Request Was Received But Is Pending
     */
    CANCEL_REQUEST_WAS_RECEIVED_BUT_IS_PENDING('P');

    private static final PendingCancelStatus[] BY_WIRE = new PendingCancelStatus[256];

    static {
        for (PendingCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PendingCancelStatus(char wire) {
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
    public static PendingCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
