package omi.bmv.bmvmarketdata.product25.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Catalogue of Type of BIVA operations on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfTrading {

    /**
     * Continuous Electronic Trading
     */
    CONTINUOUS_ELECTRONIC_TRADING('E', "Continuous Electronic Trading"),

    /**
     * Market on close (MOC)
     */
    MARKET_ON_CLOSE('C', "Market on close (MOC)"),

    /**
     * Block Trading
     */
    BLOCK_TRADING('B', "Block Trading"),

    /**
     * Debt Trading
     */
    DEBT_TRADING('D', "Debt Trading"),

    /**
     * Warrants Trading
     */
    WARRANTS_TRADING('W', "Warrants Trading");

    private final char wire;

    private final String description;

    TypeOfTrading(char wire, String description) {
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
    public static Optional<TypeOfTrading> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(CONTINUOUS_ELECTRONIC_TRADING);
            case 'C' -> Optional.of(MARKET_ON_CLOSE);
            case 'B' -> Optional.of(BLOCK_TRADING);
            case 'D' -> Optional.of(DEBT_TRADING);
            case 'W' -> Optional.of(WARRANTS_TRADING);
            default -> Optional.empty();
        };
    }
}
