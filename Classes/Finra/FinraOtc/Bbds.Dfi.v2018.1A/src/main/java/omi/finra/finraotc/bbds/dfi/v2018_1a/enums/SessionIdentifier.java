package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * This field indicates the market session of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionIdentifier {

    /**
     * All Market Sessions or Session Independent
     */
    ALL_MARKET_SESSIONS_OR_SESSION_INDEPENDENT('A', "All Market Sessions or Session Independent"),

    /**
     * US Market Session
     */
    US_MARKET_SESSION('U', "US Market Session");

    private final char wire;

    private final String description;

    SessionIdentifier(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<SessionIdentifier> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ALL_MARKET_SESSIONS_OR_SESSION_INDEPENDENT);
            case 'U' -> Optional.of(US_MARKET_SESSION);
            default -> Optional.empty();
        };
    }
}
