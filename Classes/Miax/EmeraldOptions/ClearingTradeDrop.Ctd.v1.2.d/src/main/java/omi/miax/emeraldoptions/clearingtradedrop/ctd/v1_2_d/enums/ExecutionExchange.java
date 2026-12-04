package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Option leg: Market where a customer option order was traded after routing from Emerald
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionExchange {

    /**
     * Nyse Amex
     */
    NYSE_AMEX('A', "Nyse Amex"),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('N', "Nyse Arca"),

    /**
     * Box
     */
    BOX('B', "Box"),

    /**
     * Cboe
     */
    CBOE('C', "Cboe"),

    /**
     * C2 (from CBOE)
     */
    C2('W', "C2 (from CBOE)"),

    /**
     * Ise
     */
    ISE('I', "Ise"),

    /**
     * Ise Gemini
     */
    ISE_GEMINI('H', "Ise Gemini"),

    /**
     * Ise Mercury
     */
    ISE_MERCURY('J', "Ise Mercury"),

    /**
     * Nasdaq Omx Options Market
     */
    NASDAQ_OMX_OPTIONS_MARKET('Q', "Nasdaq Omx Options Market"),

    /**
     * Nasdaq Omx Phlx Options Market
     */
    NASDAQ_OMX_PHLX_OPTIONS_MARKET('X', "Nasdaq Omx Phlx Options Market"),

    /**
     * Nasdaq Bx
     */
    NASDAQ_BX('T', "Nasdaq Bx"),

    /**
     * Bats
     */
    BATS('Z', "Bats"),

    /**
     * Edgx Options Market
     */
    EDGX_OPTIONS_MARKET('E', "Edgx Options Market"),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('P', "Miax Pearl"),

    /**
     * Miax Options
     */
    MIAX_OPTIONS('M', "Miax Options"),

    /**
     * Memx Options
     */
    MEMX_OPTIONS('U', "Memx Options"),

    /**
     * Miax Sapphire Options
     */
    MIAX_SAPPHIRE_OPTIONS('S', "Miax Sapphire Options"),

    /**
     * Iex Options
     */
    IEX_OPTIONS('V', "Iex Options"),

    /**
     * Mx 2 Options
     */
    MX_2_OPTIONS('G', "Mx 2 Options"),

    /**
     * ‘ ‘ (space) = Traded at Emerald
     */
    TRADED_AT_EMERALD(' ', "\u2018 \u2018 (space) = Traded at Emerald"),

    /**
     * Stock leg: ‘-’ = N/A (Not Applicable)
     */
    NOT_APPLICABLE('-', "Stock leg: \u2018-\u2019 = N/A (Not Applicable)");

    private final char wire;

    private final String description;

    ExecutionExchange(char wire, String description) {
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
    public static Optional<ExecutionExchange> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NYSE_AMEX);
            case 'N' -> Optional.of(NYSE_ARCA);
            case 'B' -> Optional.of(BOX);
            case 'C' -> Optional.of(CBOE);
            case 'W' -> Optional.of(C2);
            case 'I' -> Optional.of(ISE);
            case 'H' -> Optional.of(ISE_GEMINI);
            case 'J' -> Optional.of(ISE_MERCURY);
            case 'Q' -> Optional.of(NASDAQ_OMX_OPTIONS_MARKET);
            case 'X' -> Optional.of(NASDAQ_OMX_PHLX_OPTIONS_MARKET);
            case 'T' -> Optional.of(NASDAQ_BX);
            case 'Z' -> Optional.of(BATS);
            case 'E' -> Optional.of(EDGX_OPTIONS_MARKET);
            case 'P' -> Optional.of(MIAX_PEARL);
            case 'M' -> Optional.of(MIAX_OPTIONS);
            case 'U' -> Optional.of(MEMX_OPTIONS);
            case 'S' -> Optional.of(MIAX_SAPPHIRE_OPTIONS);
            case 'V' -> Optional.of(IEX_OPTIONS);
            case 'G' -> Optional.of(MX_2_OPTIONS);
            case ' ' -> Optional.of(TRADED_AT_EMERALD);
            case '-' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
