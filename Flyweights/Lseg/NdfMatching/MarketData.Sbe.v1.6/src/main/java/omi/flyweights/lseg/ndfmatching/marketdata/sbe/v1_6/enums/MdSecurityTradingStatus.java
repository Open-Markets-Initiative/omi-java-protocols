package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MDSecurityTradingStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdSecurityTradingStatus {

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
    NO_ACTIVE_SESSION((short) 199);

    private static final MdSecurityTradingStatus[] BY_WIRE = new MdSecurityTradingStatus[256];

    static {
        for (MdSecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdSecurityTradingStatus(short wire) {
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
    public static MdSecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
