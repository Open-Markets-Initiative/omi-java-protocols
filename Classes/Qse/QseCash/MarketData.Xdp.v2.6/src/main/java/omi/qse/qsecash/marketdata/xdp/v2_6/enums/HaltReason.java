package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Indicates the origin of halting for an instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0', "Not Applicable"),

    /**
     * Halted No Liquidity Provider
     */
    HALTED_NO_LIQUIDITY_PROVIDER('R', "Halted No Liquidity Provider"),

    /**
     * Opening Price Outside Collars
     */
    OPENING_PRICE_OUTSIDE_COLLARS('C', "Opening Price Outside Collars"),

    /**
     * Manuel Halting By Market Operations
     */
    MANUEL_HALTING_BY_MARKET_OPERATIONS('M', "Manuel Halting By Market Operations");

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
            case '0' -> Optional.of(NOT_APPLICABLE);
            case 'R' -> Optional.of(HALTED_NO_LIQUIDITY_PROVIDER);
            case 'C' -> Optional.of(OPENING_PRICE_OUTSIDE_COLLARS);
            case 'M' -> Optional.of(MANUEL_HALTING_BY_MARKET_OPERATIONS);
            default -> Optional.empty();
        };
    }
}
