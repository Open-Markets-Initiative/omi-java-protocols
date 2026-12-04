package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * NBBO Appendage Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboAppendageIndicator {

    /**
     * No National Bbo Change
     */
    NO_NATIONAL_BBO_CHANGE('0'),

    /**
     * No National Bbo Can Be Calculated
     */
    NO_NATIONAL_BBO_CAN_BE_CALCULATED('1'),

    /**
     * Short Form National Bbo Appendage Attached
     */
    SHORT_FORM_NATIONAL_BBO_APPENDAGE_ATTACHED('2'),

    /**
     * Long Form National Bbo Appendage Attached
     */
    LONG_FORM_NATIONAL_BBO_APPENDAGE_ATTACHED('3'),

    /**
     * Quote Contains All National Bbo Information
     */
    QUOTE_CONTAINS_ALL_NATIONAL_BBO_INFORMATION('4');

    private static final NbboAppendageIndicator[] BY_WIRE = new NbboAppendageIndicator[256];

    static {
        for (NbboAppendageIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NbboAppendageIndicator(char wire) {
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
    public static NbboAppendageIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
