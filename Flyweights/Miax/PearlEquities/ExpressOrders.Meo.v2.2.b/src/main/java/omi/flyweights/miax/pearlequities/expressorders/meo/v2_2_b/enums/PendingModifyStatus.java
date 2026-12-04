package omi.flyweights.miax.pearlequities.expressorders.meo.v2_2_b.enums;

/**
 * Modification request status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PendingModifyStatus {

    /**
     * Pending Modification Is Completed Or Pending State Is Not Applicable
     */
    PENDING_MODIFICATION_IS_COMPLETED_OR_PENDING_STATE_IS_NOT_APPLICABLE(' '),

    /**
     * Modification Request Is Sent To Another Market And Is Pending Completion
     */
    MODIFICATION_REQUEST_IS_SENT_TO_ANOTHER_MARKET_AND_IS_PENDING_COMPLETION('P'),

    /**
     * Pending Modification Request Is Rejected
     */
    PENDING_MODIFICATION_REQUEST_IS_REJECTED('X');

    private static final PendingModifyStatus[] BY_WIRE = new PendingModifyStatus[256];

    static {
        for (PendingModifyStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PendingModifyStatus(char wire) {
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
    public static PendingModifyStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
