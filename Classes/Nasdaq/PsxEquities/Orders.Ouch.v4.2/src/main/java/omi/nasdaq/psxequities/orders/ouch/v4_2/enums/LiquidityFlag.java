package omi.nasdaq.psxequities.orders.ouch.v4_2.enums;

import java.util.Optional;

/**
 * Liquidity flag the order would have received
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added
     */
    ADDED('A', "Added"),

    /**
     * Removed
     */
    REMOVED('R', "Removed"),

    /**
     * Opening Cross
     */
    OPENING_CROSS('O', "Opening Cross"),

    /**
     * Opening Cross (imbalance-only)
     */
    OPENING_CROSS_IMBALANCE_ONLY('M', "Opening Cross (imbalance-only)"),

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C', "Closing Cross"),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS_IMBALANCE_ONLY('L', "Closing Cross (imbalance-only)"),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO_CROSS('H', "Halt/IPO Cross"),

    /**
     * Halt Cross
     */
    HALT_CROSS('K', "Halt Cross"),

    /**
     * Non-displayed adding liquidity
     */
    NON_DISPLAYED_AND_ADDED_LIQUIDITY('J', "Non-displayed adding liquidity"),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m', "Removed liquidity at a midpoint"),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k', "Added liquidity via a midpoint order"),

    /**
     * Displayed added liquidity with original order size of greater than or equal to 2,000 shares. Only applicable to symbols that are set to the pro rata execution algorithm
     */
    DISPLAYED_ADDED_LIQUIDITY('V', "Displayed added liquidity with original order size of greater than or equal to 2,000 shares. Only applicable to symbols that are set to the pro rata execution algorithm");

    private final char wire;

    private final String description;

    LiquidityFlag(char wire, String description) {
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
    public static Optional<LiquidityFlag> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADDED);
            case 'R' -> Optional.of(REMOVED);
            case 'O' -> Optional.of(OPENING_CROSS);
            case 'M' -> Optional.of(OPENING_CROSS_IMBALANCE_ONLY);
            case 'C' -> Optional.of(CLOSING_CROSS);
            case 'L' -> Optional.of(CLOSING_CROSS_IMBALANCE_ONLY);
            case 'H' -> Optional.of(HALT_IPO_CROSS);
            case 'K' -> Optional.of(HALT_CROSS);
            case 'J' -> Optional.of(NON_DISPLAYED_AND_ADDED_LIQUIDITY);
            case 'm' -> Optional.of(REMOVED_LIQUIDITY_AT_A_MIDPOINT);
            case 'k' -> Optional.of(ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER);
            case 'V' -> Optional.of(DISPLAYED_ADDED_LIQUIDITY);
            default -> Optional.empty();
        };
    }
}
