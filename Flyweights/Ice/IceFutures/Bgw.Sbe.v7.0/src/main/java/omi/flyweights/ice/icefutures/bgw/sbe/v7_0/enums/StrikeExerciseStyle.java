package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * strikeExerciseStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikeExerciseStyle {

    /**
     * European
     */
    EUROPEAN((short) 0),

    /**
     * American
     */
    AMERICAN((short) 1),

    /**
     * Asian
     */
    ASIAN((short) 3),

    /**
     * strikeExerciseStyle
     */
    NO_VALUE((short) 255);

    private static final StrikeExerciseStyle[] BY_WIRE = new StrikeExerciseStyle[256];

    static {
        for (StrikeExerciseStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrikeExerciseStyle(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StrikeExerciseStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
