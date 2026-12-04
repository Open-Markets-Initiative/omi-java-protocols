package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Indicates whether the security listed underlies any loan contracts, meaning it has been admitted to the Deferred Settlement system and/or to the lending market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RepoIndicator {

    /**
     * Instrument Neither Eligible For The Srd Nor Eligible For The Loan
     */
    INSTRUMENT_NEITHER_ELIGIBLE_FOR_THE_SRD_NOR_ELIGIBLE_FOR_THE_LOAN('0', "Instrument Neither Eligible For The Srd Nor Eligible For The Loan"),

    /**
     * Instrument Eligible For The Srd And For The Loan And Lending
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_SRD_AND_FOR_THE_LOAN_AND_LENDING('1', "Instrument Eligible For The Srd And For The Loan And Lending"),

    /**
     * Instrument Eligible For The Srd But Not For The Loan And Lending
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_SRD_BUT_NOT_FOR_THE_LOAN_AND_LENDING('2', "Instrument Eligible For The Srd But Not For The Loan And Lending"),

    /**
     * Instrument Eligible For The Loan And Lending Market But Not For The
     */
    INSTRUMENT_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET_BUT_NOT_FOR_THE('3', "Instrument Eligible For The Loan And Lending Market But Not For The"),

    /**
     * Non Significant
     */
    NON_SIGNIFICANT('8', "Non Significant");

    private final char wire;

    private final String description;

    RepoIndicator(char wire, String description) {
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
    public static Optional<RepoIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(INSTRUMENT_NEITHER_ELIGIBLE_FOR_THE_SRD_NOR_ELIGIBLE_FOR_THE_LOAN);
            case '1' -> Optional.of(INSTRUMENT_ELIGIBLE_FOR_THE_SRD_AND_FOR_THE_LOAN_AND_LENDING);
            case '2' -> Optional.of(INSTRUMENT_ELIGIBLE_FOR_THE_SRD_BUT_NOT_FOR_THE_LOAN_AND_LENDING);
            case '3' -> Optional.of(INSTRUMENT_ELIGIBLE_FOR_THE_LOAN_AND_LENDING_MARKET_BUT_NOT_FOR_THE);
            case '8' -> Optional.of(NON_SIGNIFICANT);
            default -> Optional.empty();
        };
    }
}
