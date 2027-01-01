package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Morning 2: Afternoon
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimingOfInterestRateDecisionTypeCode {

    /**
     * Morning
     */
    MORNING('1'),

    /**
     * Afternoon
     */
    AFTERNOON('2');

    private static final TimingOfInterestRateDecisionTypeCode[] BY_WIRE = new TimingOfInterestRateDecisionTypeCode[256];

    static {
        for (TimingOfInterestRateDecisionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimingOfInterestRateDecisionTypeCode(char wire) {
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
    public static TimingOfInterestRateDecisionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
