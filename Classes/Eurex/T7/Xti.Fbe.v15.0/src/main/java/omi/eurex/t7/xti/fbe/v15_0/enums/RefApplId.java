package omi.eurex.t7.xti.fbe.v15_0.enums;

import java.util.Optional;

/**
 * Defines the RefApplId values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RefApplId {

    /**
     * Trade
     */
    TRADE((short) 1, "Trade"),

    /**
     * News
     */
    NEWS((short) 2, "News"),

    /**
     * Service Availability
     */
    SERVICE_AVAILABILITY((short) 3, "Service Availability"),

    /**
     * Session Data
     */
    SESSION_DATA((short) 4, "Session Data"),

    /**
     * Listener Data
     */
    LISTENER_DATA((short) 5, "Listener Data"),

    /**
     * Risk Control
     */
    RISK_CONTROL((short) 6, "Risk Control"),

    /**
     * TES Maintenance
     */
    TES_MAINTENANCE((short) 7, "TES Maintenance"),

    /**
     * TES Trade
     */
    TES_TRADE((short) 8, "TES Trade"),

    /**
     * SRQS Maintenance
     */
    SRQS_MAINTENANCE((short) 9, "SRQS Maintenance"),

    /**
     * Service Availability Market
     */
    SERVICE_AVAILABILITY_MARKET((short) 10, "Service Availability Market"),

    /**
     * Specialist Data
     */
    SPECIALIST_DATA((short) 11, "Specialist Data"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    RefApplId(short wire, String description) {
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
    public static Optional<RefApplId> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(TRADE);
            case 2 -> Optional.of(NEWS);
            case 3 -> Optional.of(SERVICE_AVAILABILITY);
            case 4 -> Optional.of(SESSION_DATA);
            case 5 -> Optional.of(LISTENER_DATA);
            case 6 -> Optional.of(RISK_CONTROL);
            case 7 -> Optional.of(TES_MAINTENANCE);
            case 8 -> Optional.of(TES_TRADE);
            case 9 -> Optional.of(SRQS_MAINTENANCE);
            case 10 -> Optional.of(SERVICE_AVAILABILITY_MARKET);
            case 11 -> Optional.of(SPECIALIST_DATA);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
