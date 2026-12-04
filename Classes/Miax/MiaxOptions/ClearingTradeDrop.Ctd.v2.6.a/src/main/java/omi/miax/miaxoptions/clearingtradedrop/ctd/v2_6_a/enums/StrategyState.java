package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_6_a.enums;

import java.util.Optional;

/**
 * Strategy State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyState {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable"),

    /**
     * Standard Auction
     */
    STANDARD_AUCTION('A', "Standard Auction"),

    /**
     * Free Trading
     */
    FREE_TRADING('F', "Free Trading"),

    /**
     * C Prime
     */
    C_PRIME('P', "C Prime"),

    /**
     * C C 2 C
     */
    CC2C('X', "C C 2 C"),

    /**
     * C Qcc
     */
    C_QCC('Q', "C Qcc"),

    /**
     * Rfc
     */
    RFC('R', "Rfc"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    StrategyState(char wire, String description) {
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
    public static Optional<StrategyState> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case 'A' -> Optional.of(STANDARD_AUCTION);
            case 'F' -> Optional.of(FREE_TRADING);
            case 'P' -> Optional.of(C_PRIME);
            case 'X' -> Optional.of(CC2C);
            case 'Q' -> Optional.of(C_QCC);
            case 'R' -> Optional.of(RFC);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
