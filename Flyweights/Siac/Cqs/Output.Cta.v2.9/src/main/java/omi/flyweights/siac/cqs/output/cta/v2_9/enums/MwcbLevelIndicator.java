package omi.flyweights.siac.cqs.output.cta.v2_9.enums;

/**
 * Identifies the threshold level that was breached.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MwcbLevelIndicator {

    /**
     * Mwcb Not Applicable
     */
    MWCB_NOT_APPLICABLE(' '),

    /**
     * Level 1 Breached
     */
    LEVEL_1_BREACHED('1'),

    /**
     * Level 2 Breached
     */
    LEVEL_2_BREACHED('2'),

    /**
     * Level 3 Breached
     */
    LEVEL_3_BREACHED('3');

    private static final MwcbLevelIndicator[] BY_WIRE = new MwcbLevelIndicator[256];

    static {
        for (MwcbLevelIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MwcbLevelIndicator(char wire) {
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
    public static MwcbLevelIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
