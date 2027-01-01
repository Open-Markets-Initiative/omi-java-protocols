package omi.euronext.optiq.orderentrygateway.sbe.v5_35.enums;

import java.util.Optional;

/**
 * tradingCapacityCross
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacityCross {

    /**
     * Dealing_on_own_account
     */
    DEALING_ON_OWN_ACCOUNT((short) 1, "Dealing_on_own_account"),

    /**
     * Matched_principal
     */
    MATCHED_PRINCIPAL((short) 2, "Matched_principal"),

    /**
     * Any_other_capacity
     */
    ANY_OTHER_CAPACITY((short) 3, "Any_other_capacity"),

    /**
     * tradingCapacityCross
     */
    NO_VALUE((short) 255, "tradingCapacityCross");

    private final short wire;

    private final String description;

    TradingCapacityCross(short wire, String description) {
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
    public static Optional<TradingCapacityCross> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DEALING_ON_OWN_ACCOUNT);
            case 2 -> Optional.of(MATCHED_PRINCIPAL);
            case 3 -> Optional.of(ANY_OTHER_CAPACITY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
