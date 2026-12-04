package omi.nasdaq.ntxequities.lastsale.itch.v2_1.enums;

import java.util.Optional;

/**
 * Indicates the primary listing market for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityClass {

    /**
     * NASDAQ-Listed Issue
     */
    NASDAQ('Q', "NASDAQ-Listed Issue"),

    /**
     * NYSE
     */
    NYSE('N', "NYSE"),

    /**
     * NYSE Amex
     */
    NYSE_AMERICAN('A', "NYSE Amex"),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P', "NYSE Arca"),

    /**
     * BATS
     */
    BATS('Z', "BATS"),

    /**
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('V', "Investors Exchange"),

    /**
     * BX-listed securities (Pending SEC approval of listing exchange)
     */
    BX_LISTED_SECURITIES('B', "BX-listed securities (Pending SEC approval of listing exchange)");

    private final char wire;

    private final String description;

    SecurityClass(char wire, String description) {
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
    public static Optional<SecurityClass> fromWire(char wire) {
        return switch (wire) {
            case 'Q' -> Optional.of(NASDAQ);
            case 'N' -> Optional.of(NYSE);
            case 'A' -> Optional.of(NYSE_AMERICAN);
            case 'P' -> Optional.of(NYSE_ARCA);
            case 'Z' -> Optional.of(BATS);
            case 'V' -> Optional.of(INVESTORS_EXCHANGE);
            case 'B' -> Optional.of(BX_LISTED_SECURITIES);
            default -> Optional.empty();
        };
    }
}
