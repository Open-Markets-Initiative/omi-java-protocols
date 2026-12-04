package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Accrued interest up/down.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AccruedInterestUpdown {

    /**
     * Blank
     */
    BLANK((short) 0),

    /**
     * Up
     */
    UP((short) 1),

    /**
     * Down
     */
    DOWN((short) 2);

    private static final AccruedInterestUpdown[] BY_WIRE = new AccruedInterestUpdown[256];

    static {
        for (AccruedInterestUpdown value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AccruedInterestUpdown(short wire) {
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
    public static AccruedInterestUpdown get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
