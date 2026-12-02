package omi.flyweights.eurex.t7.eti.fbe.v13_0.enums;

/**
 * Defines the EurexVolumeRanking values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EurexVolumeRanking {

    /**
     * Low
     */
    LOW((short) 1),

    /**
     * Medium
     */
    MEDIUM((short) 2),

    /**
     * High
     */
    HIGH((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final EurexVolumeRanking[] BY_WIRE = new EurexVolumeRanking[256];

    static {
        for (EurexVolumeRanking value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EurexVolumeRanking(short wire) {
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
    public static EurexVolumeRanking get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
