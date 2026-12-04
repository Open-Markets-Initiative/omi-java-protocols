package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums;

/**
 * FINRA ADF MPID Appendage Indicator. Populated with the FINRA ADF update if necessary.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraAdfMpidAppendageIndicator {

    /**
     * Not Applicable Quotation Originates From A Utp Participant Other Than Finra
     */
    NOT_APPLICABLE_QUOTATION_ORIGINATES_FROM_A_UTP_PARTICIPANT_OTHER_THAN_FINRA(' '),

    /**
     * No Adf Mpid Changes Current Adf Quote Does Not Affect The Finra Mpid
     */
    NO_ADF_MPID_CHANGES_CURRENT_ADF_QUOTE_DOES_NOT_AFFECT_THE_FINRA_MPID('0'),

    /**
     * No Adf Mpid Exists No Calculation Of The Finra Mpid
     */
    NO_ADF_MPID_EXISTS_NO_CALCULATION_OF_THE_FINRA_MPID('1'),

    /**
     * Adf Mpi Ds Attached Finra Mpid Was Generated
     */
    ADF_MPI_DS_ATTACHED_FINRA_MPID_WAS_GENERATED('2');

    private static final FinraAdfMpidAppendageIndicator[] BY_WIRE = new FinraAdfMpidAppendageIndicator[256];

    static {
        for (FinraAdfMpidAppendageIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinraAdfMpidAppendageIndicator(char wire) {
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
    public static FinraAdfMpidAppendageIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
