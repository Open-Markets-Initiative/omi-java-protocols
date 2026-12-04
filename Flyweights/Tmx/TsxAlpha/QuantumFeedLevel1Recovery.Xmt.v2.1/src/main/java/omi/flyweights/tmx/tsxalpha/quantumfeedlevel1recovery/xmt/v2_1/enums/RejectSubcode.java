package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

/**
 * Reason for rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectSubcode {

    /**
     * Invalid syntax.
     */
    INVALID_SYNTAX((short) 1),

    /**
     * Invalid session states/conditions.
     */
    INVALID_SESSION_STATES_OR_CONDITIONS((short) 2),

    /**
     * Invalid values.
     */
    INVALID_VALUES((short) 3),

    /**
     * Function not implemented.
     */
    FUNCTION_NOT_IMPLEMENTED((short) 4),

    /**
     * Function not allowed.
     */
    FUNCTION_NOT_ALLOWED((short) 5),

    /**
     * Function temporarily not available, but retryable.
     */
    FUNCTION_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE((short) 6),

    /**
     * Message temporarily not available, but retryable.
     */
    MESSAGE_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE((short) 7),

    /**
     * Duplicate request/message.
     */
    DUPLICATE_REQUEST_OR_MESSAGE((short) 8),

    /**
     * Others, see Message.
     */
    OTHERS_SEE_MESSAGE((short) 9);

    private static final RejectSubcode[] BY_WIRE = new RejectSubcode[256];

    static {
        for (RejectSubcode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectSubcode(short wire) {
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
    public static RejectSubcode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
