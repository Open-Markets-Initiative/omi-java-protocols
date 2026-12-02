package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Corresponds to MultilegReportingType (442) in Cboe FIX. Indicates the type of Order Execution message. 1=Single-leg instrument 2=Individual leg of multi-leg instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultilegReportingType {

    /**
     * Single-leg instrument
     */
    SINGLE_LEG_INSTRUMENT('1'),

    /**
     * Individual leg of multi-leg instrument
     */
    INDIVIDUAL_LEG_OF_MULTI_LEG_INSTRUMENT('2'),

    /**
     * Entire multi-leg instrument package
     */
    ENTIRE_MULTI_LEG_INSTRUMENT_PACKAGE('3'),

    /**
     * Last individual leg of multi-leg instrument
     */
    LAST_INDIVIDUAL_LEG_OF_MULTI_LEG_INSTRUMENT('4');

    private static final MultilegReportingType[] BY_WIRE = new MultilegReportingType[256];

    static {
        for (MultilegReportingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MultilegReportingType(char wire) {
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
    public static MultilegReportingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
