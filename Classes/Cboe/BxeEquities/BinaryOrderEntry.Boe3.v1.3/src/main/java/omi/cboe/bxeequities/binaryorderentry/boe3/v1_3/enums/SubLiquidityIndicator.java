package omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums;

import java.util.Optional;

/**
 * Additional information about an execution or an order acknowledgement; the meaning depends on the message and on BaseLiquidityIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Order Acknowledgement: GTC/GTD order reinstated from a previous day
     */
    CARRIED('R', "Order Acknowledgement: GTC/GTD order reinstated from a previous day"),

    /**
     * Added or removed: Liquidity A-LPS BBO
     */
    LIQUIDITY_A_LPS_BBO('S', "Added or removed: Liquidity A-LPS BBO"),

    /**
     * Added: joined the Cboe best price
     */
    JOINED_BEST_PRICE('J', "Added: joined the Cboe best price"),

    /**
     * Added: add liquidity from Hidden Reserve (Iceberg) order
     */
    HIDDEN_RESERVE('K', "Added: add liquidity from Hidden Reserve (Iceberg) order"),

    /**
     * Added: hidden order executed at an improved price
     */
    HIDDEN_PRICE_IMPROVED('I', "Added: hidden order executed at an improved price"),

    /**
     * Added: visible order executed at an improved price
     */
    VISIBLE_PRICE_IMPROVED('V', "Added: visible order executed at an improved price"),

    /**
     * Added or removed: Cboe Dark Pool Execution
     */
    DARK_POOL_EXECUTION('D', "Added or removed: Cboe Dark Pool Execution"),

    /**
     * Removed: removed liquidity from the Cboe Dark Pool by IOC order
     */
    DARK_POOL_IOC('T', "Removed: removed liquidity from the Cboe Dark Pool by IOC order"),

    /**
     * Auction trade: Periodic Auction (including Broker Preferencing)
     */
    PERIODIC_AUCTION('P', "Auction trade: Periodic Auction (including Broker Preferencing)"),

    /**
     * Auction trade: Cboe Closing Cross (including Broker Preferencing)
     */
    CLOSING_CROSS('C', "Auction trade: Cboe Closing Cross (including Broker Preferencing)"),

    /**
     * NULL (0x00), No Additional Information
     */
    NO_ADDITIONAL_INFORMATION('0', "NULL (0x00), No Additional Information");

    private final char wire;

    private final String description;

    SubLiquidityIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<SubLiquidityIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(CARRIED);
            case 'S' -> Optional.of(LIQUIDITY_A_LPS_BBO);
            case 'J' -> Optional.of(JOINED_BEST_PRICE);
            case 'K' -> Optional.of(HIDDEN_RESERVE);
            case 'I' -> Optional.of(HIDDEN_PRICE_IMPROVED);
            case 'V' -> Optional.of(VISIBLE_PRICE_IMPROVED);
            case 'D' -> Optional.of(DARK_POOL_EXECUTION);
            case 'T' -> Optional.of(DARK_POOL_IOC);
            case 'P' -> Optional.of(PERIODIC_AUCTION);
            case 'C' -> Optional.of(CLOSING_CROSS);
            case '0' -> Optional.of(NO_ADDITIONAL_INFORMATION);
            default -> Optional.empty();
        };
    }
}
