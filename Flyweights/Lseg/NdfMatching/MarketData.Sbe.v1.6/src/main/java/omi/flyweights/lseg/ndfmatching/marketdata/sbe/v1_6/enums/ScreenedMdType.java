package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * ScreenedMDType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ScreenedMdType {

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
     * ScreenedMDType
     */
    NO_VALUE((short) 255);

    private static final ScreenedMdType[] BY_WIRE = new ScreenedMdType[256];

    static {
        for (ScreenedMdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ScreenedMdType(short wire) {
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
    public static ScreenedMdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
