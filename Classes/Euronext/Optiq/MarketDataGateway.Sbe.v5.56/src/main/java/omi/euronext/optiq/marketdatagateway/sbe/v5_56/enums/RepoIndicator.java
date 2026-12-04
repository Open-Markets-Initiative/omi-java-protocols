package omi.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

import java.util.Optional;

/**
 * repoIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepoIndicator {

    /**
     * Instr_neither_eligible_for_SRD_or_Loan_and_Lending_Mkt
     */
    INSTRNEITHERELIGIBLEFOR_SR_DOR_LOANAND_LENDING_MKT((short) 0, "Instr_neither_eligible_for_SRD_or_Loan_and_Lending_Mkt"),

    /**
     * Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market
     */
    INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MARKET((short) 1, "Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market"),

    /**
     * Instr_eligible_for_the_SRD_long_only
     */
    INSTRELIGIBLEFORTHE_SR_DLONGONLY((short) 2, "Instr_eligible_for_the_SRD_long_only"),

    /**
     * Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only
     */
    INSTRELIGIBLEFOR_LOANAND_LENDING_MKTANDFOR_SR_DLONGONLY((short) 3, "Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only"),

    /**
     * Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt
     */
    EASYTOBORROW_INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MKT((short) 4, "Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt"),

    /**
     * Instr_eligible_for_the_Loan_and_Lending_Market
     */
    INSTRELIGIBLEFORTHE_LOANAND_LENDING_MARKET((short) 5, "Instr_eligible_for_the_Loan_and_Lending_Market"),

    /**
     * Non_significant
     */
    NONSIGNIFICANT((short) 8, "Non_significant"),

    /**
     * repoIndicator
     */
    NO_VALUE((short) 255, "repoIndicator");

    private final short wire;

    private final String description;

    RepoIndicator(short wire, String description) {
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
    public static Optional<RepoIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INSTRNEITHERELIGIBLEFOR_SR_DOR_LOANAND_LENDING_MKT);
            case 1 -> Optional.of(INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MARKET);
            case 2 -> Optional.of(INSTRELIGIBLEFORTHE_SR_DLONGONLY);
            case 3 -> Optional.of(INSTRELIGIBLEFOR_LOANAND_LENDING_MKTANDFOR_SR_DLONGONLY);
            case 4 -> Optional.of(EASYTOBORROW_INSTRELIGIBLEFOR_SR_DANDFOR_LOANAND_LENDING_MKT);
            case 5 -> Optional.of(INSTRELIGIBLEFORTHE_LOANAND_LENDING_MARKET);
            case 8 -> Optional.of(NONSIGNIFICANT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
