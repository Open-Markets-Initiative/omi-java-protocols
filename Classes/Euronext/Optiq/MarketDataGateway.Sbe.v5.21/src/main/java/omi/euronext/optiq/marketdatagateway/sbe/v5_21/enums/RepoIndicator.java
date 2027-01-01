package omi.euronext.optiq.marketdatagateway.sbe.v5_21.enums;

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
    INSTR_NEITHER_ELIGIBLE_FOR_SRD_OR_LOAN_AND_LENDING_MKT((short) 0, "Instr_neither_eligible_for_SRD_or_Loan_and_Lending_Mkt"),

    /**
     * Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market
     */
    INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MARKET((short) 1, "Instr_eligible_for_SRD_and_for_Loan_and_Lending_Market"),

    /**
     * Instr_eligible_for_the_SRD_long_only
     */
    INSTR_ELIGIBLE_FOR_THE_SRD_LONG_ONLY((short) 2, "Instr_eligible_for_the_SRD_long_only"),

    /**
     * Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only
     */
    INSTR_ELIGIBLE_FOR_LOAN_AND_LENDING_MKT_AND_FOR_SRD_LONG_ONLY((short) 3, "Instr_eligible_for_Loan_and_Lending_Mkt_and_for_SRD_long_only"),

    /**
     * Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt
     */
    EASY_TO_BORROW_INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MKT((short) 4, "Easytoborrow_Instr_eligible_for_SRD_and_for_Loan_and_Lending_Mkt"),

    /**
     * Instr_eligible_for_the_Loan_and_Lending_Market
     */
    INSTR_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET((short) 5, "Instr_eligible_for_the_Loan_and_Lending_Market"),

    /**
     * Non_significant
     */
    NON_SIGNIFICANT((short) 8, "Non_significant"),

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
            case 0 -> Optional.of(INSTR_NEITHER_ELIGIBLE_FOR_SRD_OR_LOAN_AND_LENDING_MKT);
            case 1 -> Optional.of(INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MARKET);
            case 2 -> Optional.of(INSTR_ELIGIBLE_FOR_THE_SRD_LONG_ONLY);
            case 3 -> Optional.of(INSTR_ELIGIBLE_FOR_LOAN_AND_LENDING_MKT_AND_FOR_SRD_LONG_ONLY);
            case 4 -> Optional.of(EASY_TO_BORROW_INSTR_ELIGIBLE_FOR_SRD_AND_FOR_LOAN_AND_LENDING_MKT);
            case 5 -> Optional.of(INSTR_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET);
            case 8 -> Optional.of(NON_SIGNIFICANT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
