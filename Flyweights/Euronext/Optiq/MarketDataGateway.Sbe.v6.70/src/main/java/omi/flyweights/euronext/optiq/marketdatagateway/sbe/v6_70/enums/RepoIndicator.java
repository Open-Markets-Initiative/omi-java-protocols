package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums;

/**
 * repoIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepoIndicator {

    /**
     * Instr_neither_eligible_for_SRD_or_Loan_and_Lending_Mkt
     */
    INSTR_NEITHER_ELIGIBLE_FOR_SRD_OR_LOAN_AND_LENDING_MKT((short) 0),

    /**
     * Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market
     */
    INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MARKET((short) 1),

    /**
     * Instr_eligible_for_the_SRD_long_only
     */
    INSTR_ELIGIBLE_FOR_THE_SRD_LONG_ONLY((short) 2),

    /**
     * Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only
     */
    INSTR_ELIGIBLE_FOR_LOAN_AND_LENDING_MKT_AND_FOR_SRD_LONG_ONLY((short) 3),

    /**
     * Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt
     */
    EASY_TO_BORROW_INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MKT((short) 4),

    /**
     * Instr_eligible_for_the_Loan_and_Lending_Market
     */
    INSTR_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET((short) 5),

    /**
     * Non_significant
     */
    NON_SIGNIFICANT((short) 8),

    /**
     * repoIndicator
     */
    NO_VALUE((short) 255);

    private static final RepoIndicator[] BY_WIRE = new RepoIndicator[256];

    static {
        for (RepoIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RepoIndicator(short wire) {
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
    public static RepoIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
