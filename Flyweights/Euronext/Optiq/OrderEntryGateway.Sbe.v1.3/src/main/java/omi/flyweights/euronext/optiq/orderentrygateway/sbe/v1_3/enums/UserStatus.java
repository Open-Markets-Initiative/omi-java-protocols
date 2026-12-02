package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums;

/**
 * userStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserStatus {

    /**
     * Trader_Algo_Suspended
     */
    TRADER_ALGO_SUSPENDED((short) 1),

    /**
     * Trader_Algo_Suspension_Cleared
     */
    TRADER_ALGO_SUSPENSION_CLEARED((short) 2),

    /**
     * Trader_Algo_Killed
     */
    TRADER_ALGO_KILLED((short) 3),

    /**
     * Trader_Algo_Kill_Cleared
     */
    TRADER_ALGO_KILL_CLEARED((short) 4),

    /**
     * Firm_Suspended
     */
    FIRM_SUSPENDED((short) 5),

    /**
     * Firm_Suspension_Cleared
     */
    FIRM_SUSPENSION_CLEARED((short) 6),

    /**
     * Firm_Killed
     */
    FIRM_KILLED((short) 7),

    /**
     * Firm_Kill_Cleared
     */
    FIRM_KILL_CLEARED((short) 8),

    /**
     * DEA_Suspended
     */
    DEA_SUSPENDED((short) 9),

    /**
     * DEA_Suspension_Cleared
     */
    DEA_SUSPENSION_CLEARED((short) 10),

    /**
     * DEA_Killed
     */
    DEA_KILLED((short) 11),

    /**
     * DEA_Kill_Cleared
     */
    DEA_KILL_CLEARED((short) 12);

    private static final UserStatus[] BY_WIRE = new UserStatus[256];

    static {
        for (UserStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UserStatus(short wire) {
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
    public static UserStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
