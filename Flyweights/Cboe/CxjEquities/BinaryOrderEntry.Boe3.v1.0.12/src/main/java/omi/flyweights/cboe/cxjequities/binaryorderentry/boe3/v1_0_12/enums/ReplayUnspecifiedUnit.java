package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

/**
 * Controls replay behavior for unknown units.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplayUnspecifiedUnit {

    /**
     * Fail If Unit Not Specified
     */
    FAIL_IF_UNIT_NOT_SPECIFIED('F'),

    /**
     * Replay Any Unspecified Unit From Zero
     */
    REPLAY_ANY_UNSPECIFIED_UNIT_FROM_ZERO('R'),

    /**
     * Skip Replay Of Unspecified Units
     */
    SKIP_REPLAY_OF_UNSPECIFIED_UNITS('S');

    private static final ReplayUnspecifiedUnit[] BY_WIRE = new ReplayUnspecifiedUnit[256];

    static {
        for (ReplayUnspecifiedUnit value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReplayUnspecifiedUnit(char wire) {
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
    public static ReplayUnspecifiedUnit get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
