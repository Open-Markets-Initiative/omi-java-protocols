package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * Defines the ExerciseStyle values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExerciseStyle {

    /**
     * American
     */
    AMERICAN((short) 0),

    /**
     * European
     */
    EUROPEAN((short) 1);

    private static final ExerciseStyle[] BY_WIRE = new ExerciseStyle[256];

    static {
        for (ExerciseStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExerciseStyle(short wire) {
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
    public static ExerciseStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
