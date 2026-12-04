package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * EstablishmentRejectCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EstablishmentRejectCode {

    /**
     * Unnegotiated
     */
    UNNEGOTIATED((short) 0, "Unnegotiated"),

    /**
     * AlreadyEstablished
     */
    ALREADY_ESTABLISHED((short) 1, "AlreadyEstablished"),

    /**
     * SessionBlocked
     */
    SESSION_BLOCKED((short) 2, "SessionBlocked"),

    /**
     * KeepaliveInterval
     */
    KEEPALIVE_INTERVAL((short) 3, "KeepaliveInterval"),

    /**
     * Credentials
     */
    CREDENTIALS((short) 4, "Credentials"),

    /**
     * Unspecified
     */
    UNSPECIFIED((short) 5, "Unspecified"),

    /**
     * TooFastReconnect
     */
    TOO_FAST_RECONNECT((short) 6, "TooFastReconnect");

    private final short wire;

    private final String description;

    EstablishmentRejectCode(short wire, String description) {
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
    public static Optional<EstablishmentRejectCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNNEGOTIATED);
            case 1 -> Optional.of(ALREADY_ESTABLISHED);
            case 2 -> Optional.of(SESSION_BLOCKED);
            case 3 -> Optional.of(KEEPALIVE_INTERVAL);
            case 4 -> Optional.of(CREDENTIALS);
            case 5 -> Optional.of(UNSPECIFIED);
            case 6 -> Optional.of(TOO_FAST_RECONNECT);
            default -> Optional.empty();
        };
    }
}
