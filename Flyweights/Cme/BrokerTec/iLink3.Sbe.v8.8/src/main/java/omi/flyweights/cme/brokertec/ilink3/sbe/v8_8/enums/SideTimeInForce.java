package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Indicates how long the order as specified in the side stays in effect. SideTimeInForce allows a two-sided cross order to specify order behavior separately for each side. Defaults to Day if absent.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SideTimeInForce {

    /**
     * Day
     */
    DAY((short) 0),

    /**
     * FAK
     */
    FAK((short) 3);

    private static final SideTimeInForce[] BY_WIRE = new SideTimeInForce[256];

    static {
        for (SideTimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SideTimeInForce(short wire) {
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
    public static SideTimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
