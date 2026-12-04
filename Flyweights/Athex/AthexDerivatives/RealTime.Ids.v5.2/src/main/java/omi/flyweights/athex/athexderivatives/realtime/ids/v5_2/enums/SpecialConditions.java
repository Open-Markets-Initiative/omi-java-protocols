package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The condition of the order if available
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialConditions {

    /**
     * None
     */
    NONE('N'),

    /**
     * Fill or kill
     */
    FILL_OR_KILL('F'),

    /**
     * Immediate or cancel
     */
    IMMEDIATE_OR_CANCEL('I'),

    /**
     * Stop Instrument
     */
    STOP_INSTRUMENT('S'),

    /**
     * Stop Index
     */
    STOP_INDEX('D'),

    /**
     * All or none
     */
    ALL_OR_NONE('A'),

    /**
     * Minimum fill
     */
    MINIMUM_FILL('M'),

    /**
     * Multiple of
     */
    MULTIPLE_OF('O');

    private static final SpecialConditions[] BY_WIRE = new SpecialConditions[256];

    static {
        for (SpecialConditions value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialConditions(char wire) {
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
    public static SpecialConditions get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
