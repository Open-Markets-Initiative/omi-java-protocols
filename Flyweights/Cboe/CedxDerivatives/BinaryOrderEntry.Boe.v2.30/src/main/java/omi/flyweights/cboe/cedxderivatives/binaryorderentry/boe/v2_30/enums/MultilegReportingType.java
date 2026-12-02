package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.enums;

/**
 * Defines the MultilegReportingType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultilegReportingType {

    /**
     * Single-leg /Simple instrument
     */
    SINGLE_LEG_SIMPLE_INSTRUMENT('1'),

    /**
     * Individual leg of multi-leg instrument (Options), or Sim- ple instrument execution that is part of a Spread instrument execution (Futures)
     */
    INDIVIDUAL_LEG_OF_MULTI_LEG_INSTRUMENT('2'),

    /**
     * Entire multi-leg / Spread instrument package
     */
    ENTIRE_MULTI_LEG_SPREAD_INSTRUMENT_PACKAGE('3');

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
