package omi.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

import java.util.Optional;

/**
 * haltReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HaltReason {

    /**
     * SCHEDULED
     */
    SCHEDULED((short) 1, "SCHEDULED"),

    /**
     * PRICE_FLUCTUATION_EVENT
     */
    PRICE_FLUCTUATION_EVENT((short) 2, "PRICE_FLUCTUATION_EVENT"),

    /**
     * SYSTEM_DISRUPTION
     */
    SYSTEM_DISRUPTION((short) 3, "SYSTEM_DISRUPTION"),

    /**
     * FAST_MARKET_EVENT
     */
    FAST_MARKET_EVENT((short) 4, "FAST_MARKET_EVENT"),

    /**
     * haltReason
     */
    NO_VALUE((short) 255, "haltReason");

    private final short wire;

    private final String description;

    HaltReason(short wire, String description) {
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
    public static Optional<HaltReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SCHEDULED);
            case 2 -> Optional.of(PRICE_FLUCTUATION_EVENT);
            case 3 -> Optional.of(SYSTEM_DISRUPTION);
            case 4 -> Optional.of(FAST_MARKET_EVENT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
