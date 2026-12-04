package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_19.enums;

/**
 * repoIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepoIndicator {

    /**
     * Instr_neither_eligible_for_SRD_or_Loan_and_Lending_Mkt
     */
    INSTRNEITHERELIGIBLEFOR_SR_DOR_LOANAND_LENDING_MKT((short) 0),

    /**
     * Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market
     */
    INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MARKET((short) 1),

    /**
     * Instr_eligible_for_the_SRD_long_only
     */
    INSTRELIGIBLEFORTHE_SR_DLONGONLY((short) 2),

    /**
     * Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only
     */
    INSTRELIGIBLEFOR_LOANAND_LENDING_MKTANDFOR_SR_DLONGONLY((short) 3),

    /**
     * Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt
     */
    EASYTOBORROW_INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MKT((short) 4),

    /**
     * Instr_eligible_for_the_Loan_and_Lending_Market
     */
    INSTRELIGIBLEFORTHE_LOANAND_LENDING_MARKET((short) 5),

    /**
     * Non_significant
     */
    NONSIGNIFICANT((short) 8),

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
