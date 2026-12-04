package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

import java.util.Optional;

/**
 * Reason code for logout
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogoutReasonCode {

    /**
     * User Requested
     */
    USER_REQUESTED((short) 0, "User Requested"),

    /**
     * Admin (Market Operations)
     */
    ADMIN((short) 1, "Admin (Market Operations)"),

    /**
     * Disconnect
     */
    DISCONNECT((short) 2, "Disconnect"),

    /**
     * End Of Day
     */
    END_OF_DAY((short) 3, "End Of Day"),

    /**
     * Inactivity Timeout
     */
    INACTIVITY_TIMEOUT((short) 4, "Inactivity Timeout"),

    /**
     * Protocol Error
     */
    PROTOCOL_ERROR((short) 5, "Protocol Error"),

    /**
     * Sequence Number Error
     */
    SEQUENCE_NUMBER_ERROR((short) 6, "Sequence Number Error"),

    /**
     * Maintenance
     */
    MAINTENANCE((short) 8, "Maintenance");

    private final short wire;

    private final String description;

    LogoutReasonCode(short wire, String description) {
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
    public static Optional<LogoutReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(USER_REQUESTED);
            case 1 -> Optional.of(ADMIN);
            case 2 -> Optional.of(DISCONNECT);
            case 3 -> Optional.of(END_OF_DAY);
            case 4 -> Optional.of(INACTIVITY_TIMEOUT);
            case 5 -> Optional.of(PROTOCOL_ERROR);
            case 6 -> Optional.of(SEQUENCE_NUMBER_ERROR);
            case 8 -> Optional.of(MAINTENANCE);
            default -> Optional.empty();
        };
    }
}
