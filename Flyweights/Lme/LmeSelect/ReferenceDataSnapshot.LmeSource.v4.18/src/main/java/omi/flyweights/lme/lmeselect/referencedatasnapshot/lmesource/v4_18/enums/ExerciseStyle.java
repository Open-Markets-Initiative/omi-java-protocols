package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums;

/**
 * Exercise Style. Null for futures.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExerciseStyle {

    /**
     * European
     */
    EUROPEAN((byte) 0),

    /**
     * American
     */
    AMERICAN((byte) 1),

    /**
     * Asian
     */
    ASIAN((byte) 2),

    /**
     * No Value
     */
    NO_VALUE((byte) -128);

    private static final ExerciseStyle[] BY_WIRE = new ExerciseStyle[256];

    static {
        for (ExerciseStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExerciseStyle(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExerciseStyle get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
