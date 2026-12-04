package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MDSecurityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdSecurityTradingStatusOptional {

    /**
     * Halt
     */
    HALT((short) 2),

    /**
     * Regular_Trading
     */
    REGULAR_TRADING((short) 17),

    /**
     * Post_Close
     */
    POST_CLOSE((short) 26),

    /**
     * Pre_Trading
     */
    PRE_TRADING((short) 100),

    /**
     * Pause
     */
    PAUSE((short) 111),

    /**
     * No_Active_Session
     */
    NO_ACTIVE_SESSION((short) 199),

    /**
     * MDSecurityTradingStatus
     */
    NO_VALUE((short) 255);

    private static final MdSecurityTradingStatusOptional[] BY_WIRE = new MdSecurityTradingStatusOptional[256];

    static {
        for (MdSecurityTradingStatusOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdSecurityTradingStatusOptional(short wire) {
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
    public static MdSecurityTradingStatusOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
