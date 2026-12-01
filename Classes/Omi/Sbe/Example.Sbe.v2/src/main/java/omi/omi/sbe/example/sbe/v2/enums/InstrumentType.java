package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * instrumentType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentType {

    /**
     * CTS 0 — generic CTS-eligible equity (no further classification on wire); also the default for UTP symbols before issue_symbol_directory_message has been observed.
     */
    CTA_ELIGIBLE_EQUITY((short) 0, "CTS 0 \u2014 generic CTS-eligible equity (no further classification on wire); also the default for UTP symbols before issue_symbol_directory_message has been observed."),

    /**
     * CTS 1.
     */
    LOCAL_ISSUE((short) 1, "CTS 1."),

    /**
     * CTS 2.
     */
    CORPORATE_BOND((short) 2, "CTS 2."),

    /**
     * CTS 3.
     */
    GOVERNMENT_BOND((short) 3, "CTS 3."),

    /**
     * UTDF issue_type 'C'. KRX security group ST, other stock type 0 (common). HKEX product type 1 (ordinary shares).
     */
    COMMON_STOCK((short) 4, "UTDF issue_type 'C'. KRX security group ST, other stock type 0 (common). HKEX product type 1 (ordinary shares)."),

    /**
     * UTDF issue_type 'P'. KRX security group ST, other stock type 1 (old-style preferred). HKEX product type 2 (preference shares).
     */
    PREFERRED_STOCK((short) 5, "UTDF issue_type 'P'. KRX security group ST, other stock type 1 (old-style preferred). HKEX product type 2 (preference shares)."),

    /**
     * UTDF issue_type 'A'.
     */
    AMERICAN_DEPOSITORY_RECEIPT((short) 6, "UTDF issue_type 'A'."),

    /**
     * UTDF issue_type 'F'. KRX security group DR. HKEX product type 7 (HDR ordinary shares) and 12 (HDR preference shares; not yet seen).
     */
    DEPOSITORY_RECEIPT((short) 7, "UTDF issue_type 'F'. KRX security group DR. HKEX product type 7 (HDR ordinary shares) and 12 (HDR preference shares; not yet seen)."),

    /**
     * UTDF issue_type 'O'. KRX security group FS (foreign securities: a foreign company's shares listed directly).
     */
    ORDINARY_SHARES((short) 8, "UTDF issue_type 'O'. KRX security group FS (foreign securities: a foreign company's shares listed directly)."),

    /**
     * UTDF issue_type 'S'.
     */
    SHARES_OF_BENEFICIAL_INTEREST((short) 9, "UTDF issue_type 'S'."),

    /**
     * UTDF issue_type 'U'.
     */
    UNIT((short) 10, "UTDF issue_type 'U'."),

    /**
     * UTDF issue_type 'V'. KRX security group BC (beneficiary certificates). HKEX product type 9 (other unit trusts).
     */
    UNITS_OF_BENEFICIAL_INTEREST((short) 11, "UTDF issue_type 'V'. KRX security group BC (beneficiary certificates). HKEX product type 9 (other unit trusts)."),

    /**
     * UTDF issue_type 'L'.
     */
    LIMITED_PARTNERSHIP((short) 12, "UTDF issue_type 'L'."),

    /**
     * UTDF issue_type 'W'. KRX security group SW (company warrant). HKEX product type 13 (equity warrant) and 21 (SPAC warrants; not yet seen).
     */
    WARRANT((short) 13, "UTDF issue_type 'W'. KRX security group SW (company warrant). HKEX product type 13 (equity warrant) and 21 (SPAC warrants; not yet seen)."),

    /**
     * UTDF issue_type 'R'. KRX security group SR (preemptive right certificate; not yet seen). HKEX product type 6 (rights; not yet seen).
     */
    RIGHTS((short) 14, "UTDF issue_type 'R'. KRX security group SR (preemptive right certificate; not yet seen). HKEX product type 6 (rights; not yet seen)."),

    /**
     * UTDF issue_type 'I'.
     */
    RESTRICTED_144A((short) 15, "UTDF issue_type 'I'."),

    /**
     * UTDF issue_type 'N'.
     */
    NOTE((short) 16, "UTDF issue_type 'N'."),

    /**
     * UTDF issue_type 'T'.
     */
    CONVERTIBLE_DEBENTURE((short) 17, "UTDF issue_type 'T'."),

    /**
     * UTDF issue_type 'B' — generic UTDF bond; CTS distinguishes via CorporateBond/GovernmentBond. HKEX product type 4 (bond / debt security).
     */
    BOND((short) 18, "UTDF issue_type 'B' \u2014 generic UTDF bond; CTS distinguishes via CorporateBond/GovernmentBond. HKEX product type 4 (bond / debt security)."),

    /**
     * UTDF issue_type 'Q'. KRX security group ST, other stock type 9 (other). HKEX product type 99 (others; not yet seen).
     */
    OTHER_SECURITIES((short) 19, "UTDF issue_type 'Q'. KRX security group ST, other stock type 9 (other). HKEX product type 99 (others; not yet seen)."),

    /**
     * KRX security group ST, other stock type 2 (new-style preferred: a minimum dividend).
     */
    NEW_PREFERRED_STOCK((short) 20, "KRX security group ST, other stock type 2 (new-style preferred: a minimum dividend)."),

    /**
     * KRX security group RT (REITs). HKEX product type 8 (REIT).
     */
    REAL_ESTATE_INVESTMENT_TRUST((short) 21, "KRX security group RT (REITs). HKEX product type 8 (REIT)."),

    /**
     * KRX security group MF (investment company).
     */
    INVESTMENT_COMPANY((short) 22, "KRX security group MF (investment company)."),

    /**
     * KRX security group IF (infrastructure fund).
     */
    INFRASTRUCTURE_FUND((short) 23, "KRX security group IF (infrastructure fund)."),

    /**
     * KRX security group EF (ETF) and FE (foreign ETF); not yet seen. HKEX product type 16 (equity ETF), 17 (fixed income and money market ETF), 18 (commodities ETF), and for now 10 (leveraged and inverse products).
     */
    EXCHANGE_TRADED_FUND((short) 24, "KRX security group EF (ETF) and FE (foreign ETF); not yet seen. HKEX product type 16 (equity ETF), 17 (fixed income and money market ETF), 18 (commodities ETF), and for now 10 (leveraged and inverse products)."),

    /**
     * KRX security group EN (ETN); not yet seen.
     */
    EXCHANGE_TRADED_NOTE((short) 25, "KRX security group EN (ETN); not yet seen."),

    /**
     * A covered warrant a third party issues on a stock or index. KRX security group EW (ELW; not yet seen). HKEX product type 3 (derivative warrant, DW).
     */
    DERIVATIVE_WARRANT((short) 26, "A covered warrant a third party issues on a stock or index. KRX security group EW (ELW; not yet seen). HKEX product type 3 (derivative warrant, DW)."),

    /**
     * HKEX product type 11 (callable bull / bear contract, CBBC).
     */
    CALLABLE_BULL_BEAR_CONTRACT((short) 27, "HKEX product type 11 (callable bull / bear contract, CBBC)."),

    /**
     * HKEX product type 24 (SPAC shares; not yet seen).
     */
    SPECIAL_PURPOSE_ACQUISITION_COMPANY((short) 28, "HKEX product type 24 (SPAC shares; not yet seen)."),

    /**
     * HKEX product type 15 (inline warrant; not yet seen).
     */
    INLINE_WARRANT((short) 29, "HKEX product type 15 (inline warrant; not yet seen).");

    private final short wire;

    private final String description;

    InstrumentType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<InstrumentType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CTA_ELIGIBLE_EQUITY);
            case 1 -> Optional.of(LOCAL_ISSUE);
            case 2 -> Optional.of(CORPORATE_BOND);
            case 3 -> Optional.of(GOVERNMENT_BOND);
            case 4 -> Optional.of(COMMON_STOCK);
            case 5 -> Optional.of(PREFERRED_STOCK);
            case 6 -> Optional.of(AMERICAN_DEPOSITORY_RECEIPT);
            case 7 -> Optional.of(DEPOSITORY_RECEIPT);
            case 8 -> Optional.of(ORDINARY_SHARES);
            case 9 -> Optional.of(SHARES_OF_BENEFICIAL_INTEREST);
            case 10 -> Optional.of(UNIT);
            case 11 -> Optional.of(UNITS_OF_BENEFICIAL_INTEREST);
            case 12 -> Optional.of(LIMITED_PARTNERSHIP);
            case 13 -> Optional.of(WARRANT);
            case 14 -> Optional.of(RIGHTS);
            case 15 -> Optional.of(RESTRICTED_144A);
            case 16 -> Optional.of(NOTE);
            case 17 -> Optional.of(CONVERTIBLE_DEBENTURE);
            case 18 -> Optional.of(BOND);
            case 19 -> Optional.of(OTHER_SECURITIES);
            case 20 -> Optional.of(NEW_PREFERRED_STOCK);
            case 21 -> Optional.of(REAL_ESTATE_INVESTMENT_TRUST);
            case 22 -> Optional.of(INVESTMENT_COMPANY);
            case 23 -> Optional.of(INFRASTRUCTURE_FUND);
            case 24 -> Optional.of(EXCHANGE_TRADED_FUND);
            case 25 -> Optional.of(EXCHANGE_TRADED_NOTE);
            case 26 -> Optional.of(DERIVATIVE_WARRANT);
            case 27 -> Optional.of(CALLABLE_BULL_BEAR_CONTRACT);
            case 28 -> Optional.of(SPECIAL_PURPOSE_ACQUISITION_COMPANY);
            case 29 -> Optional.of(INLINE_WARRANT);
            default -> Optional.empty();
        };
    }
}
