package omi.aquis.aquisequities.tradingprotocol.atp.v4_2.enums;

import java.util.Optional;

/**
 * Order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 1, "Limit Order"),

    /**
     * Auction On Demand Limit Order
     */
    AUCTION_ON_DEMAND_LIMIT_ORDER((short) 2, "Auction On Demand Limit Order"),

    /**
     * Auction On Demand Mid Pegged Limit
     */
    AUCTION_ON_DEMAND_MID_PEGGED_LIMIT((short) 3, "Auction On Demand Mid Pegged Limit"),

    /**
     * Auction On Demand Near Touch Pegged
     */
    AUCTION_ON_DEMAND_NEAR_TOUCH_PEGGED((short) 4, "Auction On Demand Near Touch Pegged"),

    /**
     * Market At Close
     */
    MARKET_AT_CLOSE((short) 6, "Market At Close"),

    /**
     * Post-Only Cancel Replace (POCR)
     */
    POST_ONLY_CANCEL_REPLACE((short) 8, "Post-Only Cancel Replace (POCR)"),

    /**
     * Post-Only (PO)
     */
    POST_ONLY((short) 9, "Post-Only (PO)"),

    /**
     * Restricted Pocr Order
     */
    RESTRICTED_POCR_ORDER((short) 10, "Restricted Pocr Order"),

    /**
     * Restricted Post Only Order
     */
    RESTRICTED_POST_ONLY_ORDER((short) 11, "Restricted Post Only Order"),

    /**
     * Non-display Aquis Matching Pool (AMP) order
     */
    NON_DISPLAY_AQUIS_MATCHING_POOL_ORDER((short) 12, "Non-display Aquis Matching Pool (AMP) order"),

    /**
     * Aquis Smart Mid
     */
    AQUIS_SMART_MID((short) 19, "Aquis Smart Mid");

    private final short wire;

    private final String description;

    OrderType(short wire, String description) {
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
    public static Optional<OrderType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIMIT_ORDER);
            case 2 -> Optional.of(AUCTION_ON_DEMAND_LIMIT_ORDER);
            case 3 -> Optional.of(AUCTION_ON_DEMAND_MID_PEGGED_LIMIT);
            case 4 -> Optional.of(AUCTION_ON_DEMAND_NEAR_TOUCH_PEGGED);
            case 6 -> Optional.of(MARKET_AT_CLOSE);
            case 8 -> Optional.of(POST_ONLY_CANCEL_REPLACE);
            case 9 -> Optional.of(POST_ONLY);
            case 10 -> Optional.of(RESTRICTED_POCR_ORDER);
            case 11 -> Optional.of(RESTRICTED_POST_ONLY_ORDER);
            case 12 -> Optional.of(NON_DISPLAY_AQUIS_MATCHING_POOL_ORDER);
            case 19 -> Optional.of(AQUIS_SMART_MID);
            default -> Optional.empty();
        };
    }
}
