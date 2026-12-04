package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * BOLO Appendage Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoloAppendageIndicator {

    /**
     * No Bolo Change
     */
    NO_BOLO_CHANGE('0'),

    /**
     * No Bolo Can Be Calculated
     */
    NO_BOLO_CAN_BE_CALCULATED('1'),

    /**
     * Short Form Bolo Appendage Attached
     */
    SHORT_FORM_BOLO_APPENDAGE_ATTACHED('2'),

    /**
     * Long Form Bolo Appendage Attached
     */
    LONG_FORM_BOLO_APPENDAGE_ATTACHED('3'),

    /**
     * Mpid Form Bolo Appendage Attached
     */
    MPID_FORM_BOLO_APPENDAGE_ATTACHED('5');

    private static final BoloAppendageIndicator[] BY_WIRE = new BoloAppendageIndicator[256];

    static {
        for (BoloAppendageIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BoloAppendageIndicator(char wire) {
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
    public static BoloAppendageIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
