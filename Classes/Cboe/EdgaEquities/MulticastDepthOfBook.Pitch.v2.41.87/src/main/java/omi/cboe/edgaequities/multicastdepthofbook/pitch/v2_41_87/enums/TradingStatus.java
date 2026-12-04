package omi.cboe.edgaequities.multicastdepthofbook.pitch.v2_41_87.enums;

import java.util.Optional;

/**
 * A = Accepting Orders for Queuing, E = Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27), H = Halted, L = Late / Post-Market Trading (Effective 02/01/27), O = Overnight Trading (EDGX only) (Effective 02/01/27), P = Pre-Market Trading (Effective 02/01/27), Q = Quote-Only (Cboe listings), S = Exchange Specific Suspension, T = Trading (Effective 02/01/27, Regular Trading Hours).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A', "Accepting Orders For Queuing"),

    /**
     * Effective 02/01/27
     */
    EARLY_TRADING_BYX_BZX_AND_EDGA_ONLY('E', "Effective 02/01/27"),

    /**
     * Halted
     */
    HALTED('H', "Halted"),

    /**
     * Effective 02/01/27
     */
    LATE_POST_MARKET_TRADING('L', "Effective 02/01/27"),

    /**
     * Effective 02/01/27
     */
    OVERNIGHT_TRADING_EDGX_ONLY('O', "Effective 02/01/27"),

    /**
     * Effective 02/01/27
     */
    PRE_MARKET_TRADING('P', "Effective 02/01/27"),

    /**
     * Quote Only Cboe Listings
     */
    QUOTE_ONLY_CBOE_LISTINGS('Q', "Quote Only Cboe Listings"),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S', "Exchange Specific Suspension"),

    /**
     * Effective 02/01/27, Regular Trading Hours
     */
    TRADING('T', "Effective 02/01/27, Regular Trading Hours");

    private final char wire;

    private final String description;

    TradingStatus(char wire, String description) {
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
    public static Optional<TradingStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACCEPTING_ORDERS_FOR_QUEUING);
            case 'E' -> Optional.of(EARLY_TRADING_BYX_BZX_AND_EDGA_ONLY);
            case 'H' -> Optional.of(HALTED);
            case 'L' -> Optional.of(LATE_POST_MARKET_TRADING);
            case 'O' -> Optional.of(OVERNIGHT_TRADING_EDGX_ONLY);
            case 'P' -> Optional.of(PRE_MARKET_TRADING);
            case 'Q' -> Optional.of(QUOTE_ONLY_CBOE_LISTINGS);
            case 'S' -> Optional.of(EXCHANGE_SPECIFIC_SUSPENSION);
            case 'T' -> Optional.of(TRADING);
            default -> Optional.empty();
        };
    }
}
