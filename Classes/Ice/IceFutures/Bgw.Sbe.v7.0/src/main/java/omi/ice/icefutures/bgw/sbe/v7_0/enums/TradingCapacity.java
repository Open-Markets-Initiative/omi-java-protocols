package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * tradingCapacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacity {

    /**
     * Own account
     */
    DEAL((short) 0, "Own account"),

    /**
     * Matched principal
     */
    MTCH((short) 1, "Matched principal"),

    /**
     * Any other capacity
     */
    AOTC((short) 2, "Any other capacity"),

    /**
     * tradingCapacity
     */
    NO_VALUE((short) 255, "tradingCapacity");

    private final short wire;

    private final String description;

    TradingCapacity(short wire, String description) {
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
    public static Optional<TradingCapacity> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEAL);
            case 1 -> Optional.of(MTCH);
            case 2 -> Optional.of(AOTC);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
