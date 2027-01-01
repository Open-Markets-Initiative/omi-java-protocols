package omi.flyweights.siac.cts.output.cta.v2_11_b.enums;

/**
 * Identifies the type of Summary message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SummaryMessageType {

    /**
     * Consolidated Start Of Day Summary
     */
    CONSOLIDATED_START_OF_DAY_SUMMARY('A'),

    /**
     * Participant Start Of Day Summary
     */
    PARTICIPANT_START_OF_DAY_SUMMARY('B'),

    /**
     * Consolidated End Of Day Summary
     */
    CONSOLIDATED_END_OF_DAY_SUMMARY('C'),

    /**
     * Fractional Consolidated End Of Day Summary
     */
    FRACTIONAL_CONSOLIDATED_END_OF_DAY_SUMMARY('T'),

    /**
     * Participant End Of Day Summary
     */
    PARTICIPANT_END_OF_DAY_SUMMARY('D'),

    /**
     * Fractional Participant End Of Day Summary
     */
    FRACTIONAL_PARTICIPANT_END_OF_DAY_SUMMARY('P');

    private static final SummaryMessageType[] BY_WIRE = new SummaryMessageType[256];

    static {
        for (SummaryMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SummaryMessageType(char wire) {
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
    public static SummaryMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
