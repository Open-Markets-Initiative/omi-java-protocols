package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: KOSDAQ Prime 2: KOSDAQ Venture 3: KOSDAQ Standard 4: KOSDAQ Growth A: Foreign Company(No Section Type) B: Investment Company(No Section Type) C: SPAC(No Section Type) D: ETF(No Section Type) E: Adm.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SectionTypeCode {

    /**
     * Kosdaq Prime
     */
    KOSDAQ_PRIME('1', "Kosdaq Prime"),

    /**
     * Kosdaq Venture
     */
    KOSDAQ_VENTURE('2', "Kosdaq Venture"),

    /**
     * Kosdaq Standard
     */
    KOSDAQ_STANDARD('3', "Kosdaq Standard"),

    /**
     * Kosdaq Growth
     */
    KOSDAQ_GROWTH('4', "Kosdaq Growth"),

    /**
     * Foreign Company(No Section Type)
     */
    FOREIGN_COMPANY('A', "Foreign Company(No Section Type)"),

    /**
     * Investment Company(No Section Type)
     */
    INVESTMENT_COMPANY('B', "Investment Company(No Section Type)"),

    /**
     * SPAC(No Section Type)
     */
    SPAC('C', "SPAC(No Section Type)"),

    /**
     * ETF(No Section Type)
     */
    ETF('D', "ETF(No Section Type)"),

    /**
     * Administrative Issues(No Section Type)
     */
    ADMINISTRATIVE_ISSUES('E', "Administrative Issues(No Section Type)"),

    /**
     * Investment caution Attention issue(No Section Type)
     */
    INVESTMENT_CAUTION_ATTENTION_ISSUE('F', "Investment caution Attention issue(No Section Type)"),

    /**
     * Others(No Section Type)
     */
    OTHERS('Z', "Others(No Section Type)"),

    /**
     * General Company
     */
    GENERAL_COMPANY('X', "General Company"),

    /**
     * Start Up Company
     */
    START_UP_COMPANY('Y', "Start Up Company"),

    /**
     * Crowdfunding Company
     */
    CROWDFUNDING_COMPANY('W', "Crowdfunding Company"),

    /**
     * Market Transfer Company Division
     */
    MARKET_TRANSFER_COMPANY_DIVISION('T', "Market Transfer Company Division");

    private final char wire;

    private final String description;

    SectionTypeCode(char wire, String description) {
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
    public static Optional<SectionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOSDAQ_PRIME);
            case '2' -> Optional.of(KOSDAQ_VENTURE);
            case '3' -> Optional.of(KOSDAQ_STANDARD);
            case '4' -> Optional.of(KOSDAQ_GROWTH);
            case 'A' -> Optional.of(FOREIGN_COMPANY);
            case 'B' -> Optional.of(INVESTMENT_COMPANY);
            case 'C' -> Optional.of(SPAC);
            case 'D' -> Optional.of(ETF);
            case 'E' -> Optional.of(ADMINISTRATIVE_ISSUES);
            case 'F' -> Optional.of(INVESTMENT_CAUTION_ATTENTION_ISSUE);
            case 'Z' -> Optional.of(OTHERS);
            case 'X' -> Optional.of(GENERAL_COMPANY);
            case 'Y' -> Optional.of(START_UP_COMPANY);
            case 'W' -> Optional.of(CROWDFUNDING_COMPANY);
            case 'T' -> Optional.of(MARKET_TRANSFER_COMPANY_DIVISION);
            default -> Optional.empty();
        };
    }
}
