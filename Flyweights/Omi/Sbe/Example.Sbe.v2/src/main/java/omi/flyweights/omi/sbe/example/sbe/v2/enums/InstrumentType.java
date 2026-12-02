package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * instrumentType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentType {

    /**
     * CTS 0 — generic CTS-eligible equity (no further classification on wire); also the default for UTP symbols before issue_symbol_directory_message has been observed.
     */
    CTA_ELIGIBLE_EQUITY((short) 0),

    /**
     * CTS 1.
     */
    LOCAL_ISSUE((short) 1),

    /**
     * CTS 2.
     */
    CORPORATE_BOND((short) 2),

    /**
     * CTS 3.
     */
    GOVERNMENT_BOND((short) 3),

    /**
     * UTDF issue_type 'C'. KRX security group ST, other stock type 0 (common). HKEX product type 1 (ordinary shares).
     */
    COMMON_STOCK((short) 4),

    /**
     * UTDF issue_type 'P'. KRX security group ST, other stock type 1 (old-style preferred). HKEX product type 2 (preference shares).
     */
    PREFERRED_STOCK((short) 5),

    /**
     * UTDF issue_type 'A'.
     */
    AMERICAN_DEPOSITORY_RECEIPT((short) 6),

    /**
     * UTDF issue_type 'F'. KRX security group DR. HKEX product type 7 (HDR ordinary shares) and 12 (HDR preference shares; not yet seen).
     */
    DEPOSITORY_RECEIPT((short) 7),

    /**
     * UTDF issue_type 'O'. KRX security group FS (foreign securities: a foreign company's shares listed directly).
     */
    ORDINARY_SHARES((short) 8),

    /**
     * UTDF issue_type 'S'.
     */
    SHARES_OF_BENEFICIAL_INTEREST((short) 9),

    /**
     * UTDF issue_type 'U'.
     */
    UNIT((short) 10),

    /**
     * UTDF issue_type 'V'. KRX security group BC (beneficiary certificates). HKEX product type 9 (other unit trusts).
     */
    UNITS_OF_BENEFICIAL_INTEREST((short) 11),

    /**
     * UTDF issue_type 'L'.
     */
    LIMITED_PARTNERSHIP((short) 12),

    /**
     * UTDF issue_type 'W'. KRX security group SW (company warrant). HKEX product type 13 (equity warrant) and 21 (SPAC warrants; not yet seen).
     */
    WARRANT((short) 13),

    /**
     * UTDF issue_type 'R'. KRX security group SR (preemptive right certificate; not yet seen). HKEX product type 6 (rights; not yet seen).
     */
    RIGHTS((short) 14),

    /**
     * UTDF issue_type 'I'.
     */
    RESTRICTED_144A((short) 15),

    /**
     * UTDF issue_type 'N'.
     */
    NOTE((short) 16),

    /**
     * UTDF issue_type 'T'.
     */
    CONVERTIBLE_DEBENTURE((short) 17),

    /**
     * UTDF issue_type 'B' — generic UTDF bond; CTS distinguishes via CorporateBond/GovernmentBond. HKEX product type 4 (bond / debt security).
     */
    BOND((short) 18),

    /**
     * UTDF issue_type 'Q'. KRX security group ST, other stock type 9 (other). HKEX product type 99 (others; not yet seen).
     */
    OTHER_SECURITIES((short) 19),

    /**
     * KRX security group ST, other stock type 2 (new-style preferred: a minimum dividend).
     */
    NEW_PREFERRED_STOCK((short) 20),

    /**
     * KRX security group RT (REITs). HKEX product type 8 (REIT).
     */
    REAL_ESTATE_INVESTMENT_TRUST((short) 21),

    /**
     * KRX security group MF (investment company).
     */
    INVESTMENT_COMPANY((short) 22),

    /**
     * KRX security group IF (infrastructure fund).
     */
    INFRASTRUCTURE_FUND((short) 23),

    /**
     * KRX security group EF (ETF) and FE (foreign ETF); not yet seen. HKEX product type 16 (equity ETF), 17 (fixed income and money market ETF), 18 (commodities ETF), and for now 10 (leveraged and inverse products).
     */
    EXCHANGE_TRADED_FUND((short) 24),

    /**
     * KRX security group EN (ETN); not yet seen.
     */
    EXCHANGE_TRADED_NOTE((short) 25),

    /**
     * A covered warrant a third party issues on a stock or index. KRX security group EW (ELW; not yet seen). HKEX product type 3 (derivative warrant, DW).
     */
    DERIVATIVE_WARRANT((short) 26),

    /**
     * HKEX product type 11 (callable bull / bear contract, CBBC).
     */
    CALLABLE_BULL_BEAR_CONTRACT((short) 27),

    /**
     * HKEX product type 24 (SPAC shares; not yet seen).
     */
    SPECIAL_PURPOSE_ACQUISITION_COMPANY((short) 28),

    /**
     * HKEX product type 15 (inline warrant; not yet seen).
     */
    INLINE_WARRANT((short) 29);

    private static final InstrumentType[] BY_WIRE = new InstrumentType[256];

    static {
        for (InstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static InstrumentType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
