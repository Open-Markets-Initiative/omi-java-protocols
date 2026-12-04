package omi.nasdaq.utp.snapshot.utp.v5_0.enums;

import java.util.Optional;

/**
 * FINRA ADF MPID Appendage Indicator. Populated with the FINRA ADF update if necessary.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraAdfMpidAppendageIndicator {

    /**
     * Not Applicable Quotation Originates From A Utp Participant Other Than Finra
     */
    NOT_APPLICABLE_QUOTATION_ORIGINATES_FROM_A_UTP_PARTICIPANT_OTHER_THAN_FINRA(' ', "Not Applicable Quotation Originates From A Utp Participant Other Than Finra"),

    /**
     * No Adf Mpid Changes Current Adf Quote Does Not Affect The Finra Mpid
     */
    NO_ADF_MPID_CHANGES_CURRENT_ADF_QUOTE_DOES_NOT_AFFECT_THE_FINRA_MPID('0', "No Adf Mpid Changes Current Adf Quote Does Not Affect The Finra Mpid"),

    /**
     * No Adf Mpid Exists No Calculation Of The Finra Mpid
     */
    NO_ADF_MPID_EXISTS_NO_CALCULATION_OF_THE_FINRA_MPID('1', "No Adf Mpid Exists No Calculation Of The Finra Mpid"),

    /**
     * Adf Mpi Ds Attached Finra Mpid Was Generated
     */
    ADF_MPI_DS_ATTACHED_FINRA_MPID_WAS_GENERATED('2', "Adf Mpi Ds Attached Finra Mpid Was Generated");

    private final char wire;

    private final String description;

    FinraAdfMpidAppendageIndicator(char wire, String description) {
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
    public static Optional<FinraAdfMpidAppendageIndicator> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NOT_APPLICABLE_QUOTATION_ORIGINATES_FROM_A_UTP_PARTICIPANT_OTHER_THAN_FINRA);
            case '0' -> Optional.of(NO_ADF_MPID_CHANGES_CURRENT_ADF_QUOTE_DOES_NOT_AFFECT_THE_FINRA_MPID);
            case '1' -> Optional.of(NO_ADF_MPID_EXISTS_NO_CALCULATION_OF_THE_FINRA_MPID);
            case '2' -> Optional.of(ADF_MPI_DS_ATTACHED_FINRA_MPID_WAS_GENERATED);
            default -> Optional.empty();
        };
    }
}
