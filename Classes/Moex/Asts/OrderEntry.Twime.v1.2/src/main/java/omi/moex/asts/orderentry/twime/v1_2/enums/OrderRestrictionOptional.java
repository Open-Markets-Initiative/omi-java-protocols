package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * OrderRestriction
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRestrictionOptional {

    /**
     * MarketMaker
     */
    MARKET_MAKER((byte) 5, "MarketMaker"),

    /**
     * OrderRestriction
     */
    NO_VALUE((byte) -128, "OrderRestriction");

    private final byte wire;

    private final String description;

    OrderRestrictionOptional(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<OrderRestrictionOptional> fromWire(byte wire) {
        return switch (wire) {
            case 5 -> Optional.of(MARKET_MAKER);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
