package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Type of the underlying security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * American Depositary Receipt
     */
    ADR('A', "American Depositary Receipt"),

    /**
     * Common stock
     */
    COMMON_STOCK('C', "Common stock"),

    /**
     * Debentures
     */
    DEBENTURES('D', "Debentures"),

    /**
     * Exchange traded fund
     */
    ETF('E', "Exchange traded fund"),

    /**
     * Foreign security
     */
    FOREIGN('F', "Foreign security"),

    /**
     * American Depositary Shares
     */
    ADS('H', "American Depositary Shares"),

    /**
     * Units
     */
    UNITS('I', "Units"),

    /**
     * Miscellaneous others
     */
    MISCELLANEOUS('M', "Miscellaneous others"),

    /**
     * Index linked notes
     */
    INDEX_LINKED_NOTES('L', "Index linked notes"),

    /**
     * Bonds
     */
    BONDS('N', "Bonds"),

    /**
     * Ordinary shares
     */
    ORDINARY_SHARES('O', "Ordinary shares"),

    /**
     * Preferred stock
     */
    PREFERRED_STOCK('P', "Preferred stock"),

    /**
     * Rights
     */
    RIGHTS('R', "Rights"),

    /**
     * Beneficiary interest
     */
    BENEFICIARY_INTEREST('S', "Beneficiary interest"),

    /**
     * Structured notes
     */
    STRUCTURED_NOTES('T', "Structured notes"),

    /**
     * Closed end fund
     */
    CLOSED_END_FUND('U', "Closed end fund"),

    /**
     * Warrant
     */
    WARRANT('W', "Warrant"),

    /**
     * Index
     */
    INDEX('X', "Index"),

    /**
     * Options
     */
    OPTIONS('Z', "Options");

    private final char wire;

    private final String description;

    UnderlyingType(char wire, String description) {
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
    public static Optional<UnderlyingType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADR);
            case 'C' -> Optional.of(COMMON_STOCK);
            case 'D' -> Optional.of(DEBENTURES);
            case 'E' -> Optional.of(ETF);
            case 'F' -> Optional.of(FOREIGN);
            case 'H' -> Optional.of(ADS);
            case 'I' -> Optional.of(UNITS);
            case 'M' -> Optional.of(MISCELLANEOUS);
            case 'L' -> Optional.of(INDEX_LINKED_NOTES);
            case 'N' -> Optional.of(BONDS);
            case 'O' -> Optional.of(ORDINARY_SHARES);
            case 'P' -> Optional.of(PREFERRED_STOCK);
            case 'R' -> Optional.of(RIGHTS);
            case 'S' -> Optional.of(BENEFICIARY_INTEREST);
            case 'T' -> Optional.of(STRUCTURED_NOTES);
            case 'U' -> Optional.of(CLOSED_END_FUND);
            case 'W' -> Optional.of(WARRANT);
            case 'X' -> Optional.of(INDEX);
            case 'Z' -> Optional.of(OPTIONS);
            default -> Optional.empty();
        };
    }
}
