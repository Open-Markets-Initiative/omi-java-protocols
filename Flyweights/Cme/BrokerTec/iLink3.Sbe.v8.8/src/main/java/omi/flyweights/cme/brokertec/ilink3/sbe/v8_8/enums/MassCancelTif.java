package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * If provided then only orders with this qualifier will be cancelled. If absent then all Day &amp; GT orders will be cancelled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelTif {

    /**
     * If provided then only orders with this qualifier will be cancelled. If absent then all Day &amp; GT orders will be cancelled
     */
    NO_VALUE((short) 255),

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * Good Till Cancel
     */
    GOOD_TILL_CANCEL((short) 1),

    /**
     * Good Till Date
     */
    GOOD_TILL_DATE((short) 6);

    private static final MassCancelTif[] BY_WIRE = new MassCancelTif[256];

    static {
        for (MassCancelTif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelTif(short wire) {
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
    public static MassCancelTif get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
