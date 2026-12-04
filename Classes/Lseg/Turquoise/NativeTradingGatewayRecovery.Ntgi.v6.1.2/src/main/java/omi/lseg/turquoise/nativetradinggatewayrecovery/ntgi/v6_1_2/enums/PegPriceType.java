package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Pegged Price Type of the order or trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PegPriceType {

    /**
     * Default Midpoint
     */
    DEFAULT_MIDPOINT((short) 0, "Default Midpoint"),

    /**
     * Closing Price Clse Tghl Only
     */
    CLOSING_PRICE_CLSE_TGHL_ONLY((short) 1, "Closing Price Clse Tghl Only"),

    /**
     * Midpoint
     */
    MIDPOINT((short) 2, "Midpoint"),

    /**
     * Best Bid
     */
    BEST_BID((short) 10, "Best Bid"),

    /**
     * Best Offer
     */
    BEST_OFFER((short) 11, "Best Offer");

    private final short wire;

    private final String description;

    PegPriceType(short wire, String description) {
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
    public static Optional<PegPriceType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEFAULT_MIDPOINT);
            case 1 -> Optional.of(CLOSING_PRICE_CLSE_TGHL_ONLY);
            case 2 -> Optional.of(MIDPOINT);
            case 10 -> Optional.of(BEST_BID);
            case 11 -> Optional.of(BEST_OFFER);
            default -> Optional.empty();
        };
    }
}
