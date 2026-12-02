package omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.enums;

/**
 * Data completeness indicator.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Complete {

    /**
     * Normal Data Is Complete
     */
    NORMAL_DATA_IS_COMPLETE((short) 0),

    /**
     * An Unrecoverable Gap Was Experienced In The Input Stream So Data May Not Be Complete
     */
    AN_UNRECOVERABLE_GAP_WAS_EXPERIENCED_IN_THE_INPUT_STREAM_SO_DATA_MAY_NOT_BE_COMPLETE((short) 1);

    private static final Complete[] BY_WIRE = new Complete[256];

    static {
        for (Complete value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Complete(short wire) {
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
    public static Complete get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
