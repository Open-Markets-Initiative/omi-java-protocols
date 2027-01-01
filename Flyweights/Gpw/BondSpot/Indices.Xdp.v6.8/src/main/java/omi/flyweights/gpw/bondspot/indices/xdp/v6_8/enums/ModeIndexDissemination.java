package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Mode of index dissemination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModeIndexDissemination {

    /**
     * Index Is Quoted In Determined Time Intervals
     */
    INDEX_IS_QUOTED_IN_DETERMINED_TIME_INTERVALS('C'),

    /**
     * Index Is Quoted On Determined Hours
     */
    INDEX_IS_QUOTED_ON_DETERMINED_HOURS('F');

    private static final ModeIndexDissemination[] BY_WIRE = new ModeIndexDissemination[256];

    static {
        for (ModeIndexDissemination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModeIndexDissemination(char wire) {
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
    public static ModeIndexDissemination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
