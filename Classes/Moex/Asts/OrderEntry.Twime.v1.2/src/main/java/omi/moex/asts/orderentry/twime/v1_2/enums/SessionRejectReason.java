package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * SessionRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * UserNameInvalid
     */
    USER_NAME_INVALID((short) 1, "UserNameInvalid"),

    /**
     * ValueIsIncorrect
     */
    VALUE_IS_INCORRECT((short) 5, "ValueIsIncorrect"),

    /**
     * SystemIsUnavailable
     */
    SYSTEM_IS_UNAVAILABLE((short) 100, "SystemIsUnavailable"),

    /**
     * ClOrdIdIsNotUnique
     */
    CL_ORD_ID_IS_NOT_UNIQUE((short) 101, "ClOrdIdIsNotUnique"),

    /**
     * Other
     */
    OTHER((short) 99, "Other");

    private final short wire;

    private final String description;

    SessionRejectReason(short wire, String description) {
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
    public static Optional<SessionRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(USER_NAME_INVALID);
            case 5 -> Optional.of(VALUE_IS_INCORRECT);
            case 100 -> Optional.of(SYSTEM_IS_UNAVAILABLE);
            case 101 -> Optional.of(CL_ORD_ID_IS_NOT_UNIQUE);
            case 99 -> Optional.of(OTHER);
            default -> Optional.empty();
        };
    }
}
