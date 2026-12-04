package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Permission type assigned to the gateway session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionType {

    /**
     * Customer and/or Equities Market Maker session
     */
    CUSTOMER((short) 1, "Customer and/or Equities Market Maker session"),

    /**
     * Service Bureau session
     */
    SERVICE_BUREAU((short) 2, "Service Bureau session"),

    /**
     * Options Market Maker session
     */
    OPTIONS_MARKET_MAKER((short) 4, "Options Market Maker session"),

    /**
     * Risk Administrator session
     */
    RISK_ADMIN((short) 12, "Risk Administrator session");

    private final short wire;

    private final String description;

    UserSessionType(short wire, String description) {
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
    public static Optional<UserSessionType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CUSTOMER);
            case 2 -> Optional.of(SERVICE_BUREAU);
            case 4 -> Optional.of(OPTIONS_MARKET_MAKER);
            case 12 -> Optional.of(RISK_ADMIN);
            default -> Optional.empty();
        };
    }
}
