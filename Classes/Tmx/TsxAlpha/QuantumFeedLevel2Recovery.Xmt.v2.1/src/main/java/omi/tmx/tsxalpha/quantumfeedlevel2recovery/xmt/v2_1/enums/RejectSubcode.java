package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums;

import java.util.Optional;

/**
 * Reason for rejection.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectSubcode {

    /**
     * Invalid syntax.
     */
    INVALID_SYNTAX((short) 1, "Invalid syntax."),

    /**
     * Invalid session states/conditions.
     */
    INVALID_SESSION_STATES_OR_CONDITIONS((short) 2, "Invalid session states/conditions."),

    /**
     * Invalid values.
     */
    INVALID_VALUES((short) 3, "Invalid values."),

    /**
     * Function not implemented.
     */
    FUNCTION_NOT_IMPLEMENTED((short) 4, "Function not implemented."),

    /**
     * Function not allowed.
     */
    FUNCTION_NOT_ALLOWED((short) 5, "Function not allowed."),

    /**
     * Function temporarily not available, but retryable.
     */
    FUNCTION_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE((short) 6, "Function temporarily not available, but retryable."),

    /**
     * Message temporarily not available, but retryable.
     */
    MESSAGE_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE((short) 7, "Message temporarily not available, but retryable."),

    /**
     * Duplicate request/message.
     */
    DUPLICATE_REQUEST_OR_MESSAGE((short) 8, "Duplicate request/message."),

    /**
     * Others, see Message.
     */
    OTHERS_SEE_MESSAGE((short) 9, "Others, see Message.");

    private final short wire;

    private final String description;

    RejectSubcode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<RejectSubcode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INVALID_SYNTAX);
            case 2 -> Optional.of(INVALID_SESSION_STATES_OR_CONDITIONS);
            case 3 -> Optional.of(INVALID_VALUES);
            case 4 -> Optional.of(FUNCTION_NOT_IMPLEMENTED);
            case 5 -> Optional.of(FUNCTION_NOT_ALLOWED);
            case 6 -> Optional.of(FUNCTION_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE);
            case 7 -> Optional.of(MESSAGE_TEMPORARILY_NOT_AVAILABLE_BUT_RETRYABLE);
            case 8 -> Optional.of(DUPLICATE_REQUEST_OR_MESSAGE);
            case 9 -> Optional.of(OTHERS_SEE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
