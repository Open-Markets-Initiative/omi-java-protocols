package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * FINRA ADF MPID Appendage Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraAdfMpidAppendageIndicator {

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * No ADF MPID changes
     */
    NO_ADF_MPID_CHANGES('0'),

    /**
     * No ADF MPID exists
     */
    NO_ADF_MPID_EXISTS('1'),

    /**
     * ADF MPIDs attached
     */
    ADF_MPI_DS_ATTACHED('2');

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
