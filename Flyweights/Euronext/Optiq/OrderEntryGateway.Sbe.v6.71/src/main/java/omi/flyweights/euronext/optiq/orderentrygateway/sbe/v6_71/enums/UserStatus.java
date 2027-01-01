package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums;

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
    DEA_KILL_CLEARED((short) 12),

    /**
     * Trader_Algo_Suspended_by_Risk_Manager
     */
    TRADER_ALGO_SUSPENDED_BY_RISK_MANAGER((short) 13),

    /**
     * Trader_Algo_Unsuspended_by_Risk_Manager
     */
    TRADER_ALGO_UNSUSPENDED_BY_RISK_MANAGER((short) 14),

    /**
     * Firm_Suspended_by_Risk_Manager
     */
    FIRM_SUSPENDED_BY_RISK_MANAGER((short) 15),

    /**
     * Firm_Unsuspended_by_Risk_Manager
     */
    FIRM_UNSUSPENDED_BY_RISK_MANAGER((short) 16),

    /**
     * DEA_Suspended_by_Risk_Manager
     */
    DEA_SUSPENDED_BY_RISK_MANAGER((short) 17),

    /**
     * DEA_Unsuspended_by_Risk_Manager
     */
    DEA_UNSUSPENDED_BY_RISK_MANAGER((short) 18),

    /**
     * Logical_Access_Suspended_by_Risk_Manager
     */
    LOGICAL_ACCESS_SUSPENDED_BY_RISK_MANAGER((short) 19),

    /**
     * Logical_Access_Unsuspended_by_Risk_Manager
     */
    LOGICAL_ACCESS_UNSUSPENDED_BY_RISK_MANAGER((short) 20),

    /**
     * Trader_Algo_Blocked_by_Risk_Manager
     */
    TRADER_ALGO_BLOCKED_BY_RISK_MANAGER((short) 21),

    /**
     * Trader_Algo_Unblocked_by_Risk_Manager
     */
    TRADER_ALGO_UNBLOCKED_BY_RISK_MANAGER((short) 22),

    /**
     * Firm_Blocked_by_Risk_Manager
     */
    FIRM_BLOCKED_BY_RISK_MANAGER((short) 23),

    /**
     * Firm_Unblocked_by_Risk_Manager
     */
    FIRM_UNBLOCKED_BY_RISK_MANAGER((short) 24),

    /**
     * DEA_Blocked_by_Risk_Manager
     */
    DEA_BLOCKED_BY_RISK_MANAGER((short) 25),

    /**
     * DEA_Unblocked_by_Risk_Manager
     */
    DEA_UNBLOCKED_BY_RISK_MANAGER((short) 26),

    /**
     * Logical_Access_Blocked_by_Risk_Manager
     */
    LOGICAL_ACCESS_BLOCKED_BY_RISK_MANAGER((short) 27),

    /**
     * Logical_Access_Unblocked_by_Risk_Manager
     */
    LOGICAL_ACCESS_UNBLOCKED_BY_RISK_MANAGER((short) 28),

    /**
     * Order_Size_Limit_Activated_by_Risk_Manager
     */
    ORDER_SIZE_LIMIT_ACTIVATED_BY_RISK_MANAGER((short) 29),

    /**
     * Order_Size_Limit_Deactivated_by_Risk_Manager
     */
    ORDER_SIZE_LIMIT_DEACTIVATED_BY_RISK_MANAGER((short) 30),

    /**
     * OAL_Activated_for_a_Firm_by_Risk_Manager
     */
    OAL_ACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 31),

    /**
     * OAL_Deactivated_for_a_Firm_by_Risk_Manager
     */
    OAL_DEACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 32),

    /**
     * OAL_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    OAL_ACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 33),

    /**
     * OAL_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    OAL_DEACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 34),

    /**
     * MEP_Activated_by_Risk_Manager
     */
    MEP_ACTIVATED_BY_RISK_MANAGER((short) 35),

    /**
     * MEP_Deactivated_by_Risk_Manager
     */
    MEP_DEACTIVATED_BY_RISK_MANAGER((short) 36),

    /**
     * MEP_Action_Activated__Accept_only_actions_decreasing_position
     */
    MEP_ACTION_ACTIVATED_ACCEPT_ONLY_ACTIONS_DECREASING_POSITION((short) 37),

    /**
     * MEP_Action_Activated__Incoming_requests_are_blocked
     */
    MEP_ACTION_ACTIVATED_INCOMING_REQUESTS_ARE_BLOCKED((short) 38),

    /**
     * MEP_Action_Activated__Book_purged_and_incoming_requests_blocked
     */
    MEP_ACTION_ACTIVATED_BOOK_PURGED_AND_INCOMING_REQUESTS_BLOCKED((short) 39),

    /**
     * MEP_Action_Activated__No_Action__Alert_Only
     */
    MEP_ACTION_ACTIVATED_NO_ACTION_ALERT_ONLY((short) 40),

    /**
     * No_Action_in_place
     */
    NO_ACTION_IN_PLACE((short) 41),

    /**
     * UOR_Activated_for_a_Firm_by_Risk_Manager
     */
    UOR_ACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 42),

    /**
     * UOR_Deactivated_for_a_Firm_by_Risk_Manager
     */
    UOR_DEACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 43),

    /**
     * UOR_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    UOR_ACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 44),

    /**
     * UOR_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    UOR_DEACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 45),

    /**
     * OSL_Activated_for_a_Firm_by_Risk_Manager
     */
    OSL_ACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 46),

    /**
     * OSL_Deactivated_for_a_Firm_by_Risk_Manager
     */
    OSL_DEACTIVATED_FOR_A_FIRM_BY_RISK_MANAGER((short) 47),

    /**
     * OSL_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    OSL_ACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 48),

    /**
     * OSL_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    OSL_DEACTIVATED_FOR_A_LOGICAL_ACCESS_BY_RISK_MANAGER((short) 49);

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
