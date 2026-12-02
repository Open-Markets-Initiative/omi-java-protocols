package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums;

/**
 * Defines the MultilegReportingType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultilegReportingType {

    /**
     * Simple instrument execution
     */
    SIMPLE_INSTRUMENT_EXECUTION('1'),

    /**
     * Simple instrument execution that is part of a Spread execution
     */
    SIMPLE_INSTRUMENT_EXECUTION_THAT_IS_PART_OF_A_SPREAD_EXECUTION('2'),

    /**
     * Spread instrument execution
     */
    SPREAD_INSTRUMENT_EXECUTION('3');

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
