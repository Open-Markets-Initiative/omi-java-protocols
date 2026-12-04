package omi.memx.memxequities.memo.sbe.v1_8.enums;

import java.util.Optional;

/**
 * Market of execution for last fill, or an indication of the market where an order was routed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastMkt {

    /**
     * MEMX
     */
    MEMX('U', "MEMX"),

    /**
     * Nasdaq
     */
    NASDAQ('Q', "Nasdaq"),

    /**
     * NasdaqBX
     */
    NASDAQ_BX('B', "NasdaqBX"),

    /**
     * NasdaqPSX
     */
    NASDAQ_PSX('X', "NasdaqPSX"),

    /**
     * NYSE
     */
    NYSE('N', "NYSE"),

    /**
     * ARCA
     */
    ARCA('P', "ARCA"),

    /**
     * NYSEAmerican
     */
    NYSE_AMERICAN('A', "NYSEAmerican"),

    /**
     * NYSEChicago
     */
    NYSE_CHICAGO('M', "NYSEChicago"),

    /**
     * NYSENational
     */
    NYSE_NATIONAL('C', "NYSENational"),

    /**
     * EDGX
     */
    EDGX('K', "EDGX"),

    /**
     * EDGA
     */
    EDGA('J', "EDGA"),

    /**
     * BATS
     */
    BATS('Z', "BATS"),

    /**
     * BATSY
     */
    BATSY('Y', "BATSY"),

    /**
     * IEX
     */
    IEX('V', "IEX"),

    /**
     * LTSE
     */
    LTSE('L', "LTSE"),

    /**
     * EPRL
     */
    EPRL('H', "EPRL"),

    /**
     * NullValue
     */
    NULL_VALUE(' ', "NullValue");

    private final char wire;

    private final String description;

    LastMkt(char wire, String description) {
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
    public static Optional<LastMkt> fromWire(char wire) {
        return switch (wire) {
            case 'U' -> Optional.of(MEMX);
            case 'Q' -> Optional.of(NASDAQ);
            case 'B' -> Optional.of(NASDAQ_BX);
            case 'X' -> Optional.of(NASDAQ_PSX);
            case 'N' -> Optional.of(NYSE);
            case 'P' -> Optional.of(ARCA);
            case 'A' -> Optional.of(NYSE_AMERICAN);
            case 'M' -> Optional.of(NYSE_CHICAGO);
            case 'C' -> Optional.of(NYSE_NATIONAL);
            case 'K' -> Optional.of(EDGX);
            case 'J' -> Optional.of(EDGA);
            case 'Z' -> Optional.of(BATS);
            case 'Y' -> Optional.of(BATSY);
            case 'V' -> Optional.of(IEX);
            case 'L' -> Optional.of(LTSE);
            case 'H' -> Optional.of(EPRL);
            case ' ' -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
