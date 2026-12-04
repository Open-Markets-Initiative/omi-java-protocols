package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the origin of halting for an instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Halted No Liquidity Provider
     */
    HALTED_NO_LIQUIDITY_PROVIDER('R', "Halted No Liquidity Provider"),

    /**
     * Trade Price Outside Dynamic Collars
     */
    TRADE_PRICE_OUTSIDE_DYNAMIC_COLLARS('C', "Trade Price Outside Dynamic Collars"),

    /**
     * Manual Halting By Market Operations
     */
    MANUAL_HALTING_BY_MARKET_OPERATIONS('M', "Manual Halting By Market Operations"),

    /**
     * Regulatory Halting Deactivating Barrier Reached
     */
    REGULATORY_HALTING_DEACTIVATING_BARRIER_REACHED('W', "Regulatory Halting Deactivating Barrier Reached"),

    /**
     * Regulatory Halting Underlying Halted
     */
    REGULATORY_HALTING_UNDERLYING_HALTED('X', "Regulatory Halting Underlying Halted"),

    /**
     * Regulatory Halting By Mo
     */
    REGULATORY_HALTING_BY_MO('G', "Regulatory Halting By Mo"),

    /**
     * Trade Price Outside Static Collars
     */
    TRADE_PRICE_OUTSIDE_STATIC_COLLARS('S', "Trade Price Outside Static Collars"),

    /**
     * Number Of Orders Alert
     */
    NUMBER_OF_ORDERS_ALERT('A', "Number Of Orders Alert"),

    /**
     * Instrument Not Halted Or Information Not Available
     */
    INSTRUMENT_NOT_HALTED_OR_INFORMATION_NOT_AVAILABLE(' ', "Instrument Not Halted Or Information Not Available");

    private final char wire;

    private final String description;

    HaltReason(char wire, String description) {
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
    public static Optional<HaltReason> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(HALTED_NO_LIQUIDITY_PROVIDER);
            case 'C' -> Optional.of(TRADE_PRICE_OUTSIDE_DYNAMIC_COLLARS);
            case 'M' -> Optional.of(MANUAL_HALTING_BY_MARKET_OPERATIONS);
            case 'W' -> Optional.of(REGULATORY_HALTING_DEACTIVATING_BARRIER_REACHED);
            case 'X' -> Optional.of(REGULATORY_HALTING_UNDERLYING_HALTED);
            case 'G' -> Optional.of(REGULATORY_HALTING_BY_MO);
            case 'S' -> Optional.of(TRADE_PRICE_OUTSIDE_STATIC_COLLARS);
            case 'A' -> Optional.of(NUMBER_OF_ORDERS_ALERT);
            case ' ' -> Optional.of(INSTRUMENT_NOT_HALTED_OR_INFORMATION_NOT_AVAILABLE);
            default -> Optional.empty();
        };
    }
}
