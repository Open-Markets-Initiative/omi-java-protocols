package omi.cboe.edgaequities.summarydepth.csdp.v1_0_10.enums;

import java.util.Optional;

/**
 * Halt Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A', "Accepting Orders For Queuing"),

    /**
     * Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27)
     */
    EARLY_TRADING('E', "Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27)"),

    /**
     * Halted
     */
    HALTED('H', "Halted"),

    /**
     * Late / Post-Market Trading (Effective 02/01/27)
     */
    LATE_POST_MARKET_TRADING('L', "Late / Post-Market Trading (Effective 02/01/27)"),

    /**
     * Pre-Market Trading (Effective 02/01/27)
     */
    PRE_MARKET_TRADING('P', "Pre-Market Trading (Effective 02/01/27)"),

    /**
     * Quote-Only (Cboe listings)
     */
    QUOTE_ONLY('Q', "Quote-Only (Cboe listings)"),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S', "Exchange Specific Suspension"),

    /**
     * Trading (Effective 02/01/27, Regular Trading Hours)
     */
    TRADING('T', "Trading (Effective 02/01/27, Regular Trading Hours)");

    private final char wire;

    private final String description;

    HaltStatus(char wire, String description) {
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
    public static Optional<HaltStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACCEPTING_ORDERS_FOR_QUEUING);
            case 'E' -> Optional.of(EARLY_TRADING);
            case 'H' -> Optional.of(HALTED);
            case 'L' -> Optional.of(LATE_POST_MARKET_TRADING);
            case 'P' -> Optional.of(PRE_MARKET_TRADING);
            case 'Q' -> Optional.of(QUOTE_ONLY);
            case 'S' -> Optional.of(EXCHANGE_SPECIFIC_SUSPENSION);
            case 'T' -> Optional.of(TRADING);
            default -> Optional.empty();
        };
    }
}
