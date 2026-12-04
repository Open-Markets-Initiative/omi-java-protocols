package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RepoIndicator {

    /**
     * Instrument Neither Eligible For The Srd Nor Eligible For The Loan
     */
    INSTRUMENT_NEITHER_ELIGIBLE_FOR_THE_SRD_NOR_ELIGIBLE_FOR_THE_LOAN('0'),

    /**
     * Instrument Eligible For The Srd And For The Loan And Lending
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_SRD_AND_FOR_THE_LOAN_AND_LENDING('1'),

    /**
     * Instrument Eligible For The Srd But Not For The Loan And Lending
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_SRD_BUT_NOT_FOR_THE_LOAN_AND_LENDING('2'),

    /**
     * Instrument Eligible For The Loan And Lending Market But Not For The
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET_BUT_NOT_FOR_THE('3'),

    /**
     * Non Significant
     */
    NON_SIGNIFICANT('8');

    private static final RepoIndicator[] BY_WIRE = new RepoIndicator[256];

    static {
        for (RepoIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RepoIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RepoIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
