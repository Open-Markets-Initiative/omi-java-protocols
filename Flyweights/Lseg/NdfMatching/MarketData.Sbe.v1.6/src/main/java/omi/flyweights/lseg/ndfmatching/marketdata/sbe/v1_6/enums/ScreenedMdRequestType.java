package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * ScreenedMDRequestType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ScreenedMdRequestType {

    /**
     * Unscreened
     */
    UNSCREENED((short) 0),

    /**
     * Screened
     */
    SCREENED((short) 1),

    /**
     * Both
     */
    BOTH((short) 2),

    /**
     * ScreenedMDRequestType
     */
    NO_VALUE((short) 255);

    private static final ScreenedMdRequestType[] BY_WIRE = new ScreenedMdRequestType[256];

    static {
        for (ScreenedMdRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ScreenedMdRequestType(short wire) {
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
    public static ScreenedMdRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
