package omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.enums;

/**
 * Corresponds to MultilegReportingType (442) in Cboe FIX.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultilegReportingType {

    /**
     * Single Leg Instrument
     */
    SINGLE_LEG_INSTRUMENT('1'),

    /**
     * Individual Leg Of Multileg Instrument
     */
    INDIVIDUAL_LEG_OF_MULTILEG_INSTRUMENT('2'),

    /**
     * Entire Multileg Package
     */
    ENTIRE_MULTILEG_PACKAGE('3');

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
