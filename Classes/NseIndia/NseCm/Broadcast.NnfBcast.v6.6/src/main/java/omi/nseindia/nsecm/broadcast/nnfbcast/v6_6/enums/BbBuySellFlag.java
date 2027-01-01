package omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

import java.util.Optional;

/**
 * Whether there is a buyback or market maker order on the buy or sell side at the price point.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BbBuySellFlag {

    /**
     * No Buyback Order And No Market Maker Order
     */
    NO_BUYBACK_ORDER_AND_NO_MARKET_MAKER_ORDER((short) 0, "No Buyback Order And No Market Maker Order"),

    /**
     * Buyback Order
     */
    BUYBACK_ORDER((short) 1, "Buyback Order"),

    /**
     * Market Maker Order
     */
    MARKET_MAKER_ORDER((short) 2, "Market Maker Order"),

    /**
     * Buyback Order And Market Maker Order
     */
    BUYBACK_ORDER_AND_MARKET_MAKER_ORDER((short) 3, "Buyback Order And Market Maker Order");

    private final short wire;

    private final String description;

    BbBuySellFlag(short wire, String description) {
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
    public static Optional<BbBuySellFlag> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_BUYBACK_ORDER_AND_NO_MARKET_MAKER_ORDER);
            case 1 -> Optional.of(BUYBACK_ORDER);
            case 2 -> Optional.of(MARKET_MAKER_ORDER);
            case 3 -> Optional.of(BUYBACK_ORDER_AND_MARKET_MAKER_ORDER);
            default -> Optional.empty();
        };
    }
}
