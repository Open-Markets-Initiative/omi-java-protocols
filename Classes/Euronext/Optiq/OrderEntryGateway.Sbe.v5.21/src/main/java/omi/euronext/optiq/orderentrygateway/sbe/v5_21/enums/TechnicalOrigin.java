package omi.euronext.optiq.orderentrygateway.sbe.v5_21.enums;

import java.util.Optional;

/**
 * technicalOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TechnicalOrigin {

    /**
     * Index_trading_arbitrage
     */
    INDEX_TRADING_ARBITRAGE((short) 1, "Index_trading_arbitrage"),

    /**
     * Portfolio_strategy
     */
    PORTFOLIO_STRATEGY((short) 2, "Portfolio_strategy"),

    /**
     * Unwind_order
     */
    UNWIND_ORDER((short) 3, "Unwind_order"),

    /**
     * Other_orders__default
     */
    OTHER_ORDERS_DEFAULT((short) 4, "Other_orders__default"),

    /**
     * Cross_margining
     */
    CROSS_MARGINING((short) 5, "Cross_margining"),

    /**
     * technicalOrigin
     */
    NO_VALUE((short) 255, "technicalOrigin");

    private final short wire;

    private final String description;

    TechnicalOrigin(short wire, String description) {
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
    public static Optional<TechnicalOrigin> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(INDEX_TRADING_ARBITRAGE);
            case 2 -> Optional.of(PORTFOLIO_STRATEGY);
            case 3 -> Optional.of(UNWIND_ORDER);
            case 4 -> Optional.of(OTHER_ORDERS_DEFAULT);
            case 5 -> Optional.of(CROSS_MARGINING);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
