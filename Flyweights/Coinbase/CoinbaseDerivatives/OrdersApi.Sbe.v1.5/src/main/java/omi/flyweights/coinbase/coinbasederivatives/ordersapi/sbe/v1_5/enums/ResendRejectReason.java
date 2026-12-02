package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_5.enums;

/**
 * rejectReason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ResendRejectReason {

    /**
     * BEGIN_EXEC_ID_TOO_SMALL
     */
    BEGIN_EXEC_ID_TOO_SMALL((byte) 1),

    /**
     * END_EXEC_ID_TOO_LARGE
     */
    END_EXEC_ID_TOO_LARGE((byte) 2),

    /**
     * RESEND_ALREADY_IN_PROGRESS
     */
    RESEND_ALREADY_IN_PROGRESS((byte) 3),

    /**
     * TOO_MANY_RESEND_REQUESTS
     */
    TOO_MANY_RESEND_REQUESTS((byte) 4),

    /**
     * SERVER_ERROR
     */
    SERVER_ERROR((byte) 5);

    private static final ResendRejectReason[] BY_WIRE = new ResendRejectReason[256];

    static {
        for (ResendRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ResendRejectReason(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ResendRejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
