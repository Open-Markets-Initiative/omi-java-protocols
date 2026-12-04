package omi.euronext.optiq.orderentrygateway.sbe.v6_65.enums;

import java.util.Optional;

/**
 * userStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserStatus {

    /**
     * Trader_Algo_Suspended
     */
    TRADER_ALGO_SUSPENDED((short) 1, "Trader_Algo_Suspended"),

    /**
     * Trader_Algo_Suspension_Cleared
     */
    TRADER_ALGO_SUSPENSION_CLEARED((short) 2, "Trader_Algo_Suspension_Cleared"),

    /**
     * Trader_Algo_Killed
     */
    TRADER_ALGO_KILLED((short) 3, "Trader_Algo_Killed"),

    /**
     * Trader_Algo_Kill_Cleared
     */
    TRADER_ALGO_KILL_CLEARED((short) 4, "Trader_Algo_Kill_Cleared"),

    /**
     * Firm_Suspended
     */
    FIRM_SUSPENDED((short) 5, "Firm_Suspended"),

    /**
     * Firm_Suspension_Cleared
     */
    FIRM_SUSPENSION_CLEARED((short) 6, "Firm_Suspension_Cleared"),

    /**
     * Firm_Killed
     */
    FIRM_KILLED((short) 7, "Firm_Killed"),

    /**
     * Firm_Kill_Cleared
     */
    FIRM_KILL_CLEARED((short) 8, "Firm_Kill_Cleared"),

    /**
     * DEA_Suspended
     */
    DEA_SUSPENDED((short) 9, "DEA_Suspended"),

    /**
     * DEA_Suspension_Cleared
     */
    DEA_SUSPENSION_CLEARED((short) 10, "DEA_Suspension_Cleared"),

    /**
     * DEA_Killed
     */
    DEA_KILLED((short) 11, "DEA_Killed"),

    /**
     * DEA_Kill_Cleared
     */
    DEA_KILL_CLEARED((short) 12, "DEA_Kill_Cleared"),

    /**
     * Trader_Algo_Suspended_by_Risk_Manager
     */
    TRADER_ALGO_SUSPENDEDBY_RISK_MANAGER((short) 13, "Trader_Algo_Suspended_by_Risk_Manager"),

    /**
     * Trader_Algo_Unsuspended_by_Risk_Manager
     */
    TRADER_ALGO_UNSUSPENDEDBY_RISK_MANAGER((short) 14, "Trader_Algo_Unsuspended_by_Risk_Manager"),

    /**
     * Firm_Suspended_by_Risk_Manager
     */
    FIRM_SUSPENDEDBY_RISK_MANAGER((short) 15, "Firm_Suspended_by_Risk_Manager"),

    /**
     * Firm_Unsuspended_by_Risk_Manager
     */
    FIRM_UNSUSPENDEDBY_RISK_MANAGER((short) 16, "Firm_Unsuspended_by_Risk_Manager"),

    /**
     * DEA_Suspended_by_Risk_Manager
     */
    DEA_SUSPENDEDBY_RISK_MANAGER((short) 17, "DEA_Suspended_by_Risk_Manager"),

    /**
     * DEA_Unsuspended_by_Risk_Manager
     */
    DEA_UNSUSPENDEDBY_RISK_MANAGER((short) 18, "DEA_Unsuspended_by_Risk_Manager"),

    /**
     * Logical_Access_Suspended_by_Risk_Manager
     */
    LOGICAL_ACCESS_SUSPENDEDBY_RISK_MANAGER((short) 19, "Logical_Access_Suspended_by_Risk_Manager"),

    /**
     * Logical_Access_Unsuspended_by_Risk_Manager
     */
    LOGICAL_ACCESS_UNSUSPENDEDBY_RISK_MANAGER((short) 20, "Logical_Access_Unsuspended_by_Risk_Manager"),

    /**
     * Trader_Algo_Blocked_by_Risk_Manager
     */
    TRADER_ALGO_BLOCKEDBY_RISK_MANAGER((short) 21, "Trader_Algo_Blocked_by_Risk_Manager"),

    /**
     * Trader_Algo_Unblocked_by_Risk_Manager
     */
    TRADER_ALGO_UNBLOCKEDBY_RISK_MANAGER((short) 22, "Trader_Algo_Unblocked_by_Risk_Manager"),

    /**
     * Firm_Blocked_by_Risk_Manager
     */
    FIRM_BLOCKEDBY_RISK_MANAGER((short) 23, "Firm_Blocked_by_Risk_Manager"),

    /**
     * Firm_Unblocked_by_Risk_Manager
     */
    FIRM_UNBLOCKEDBY_RISK_MANAGER((short) 24, "Firm_Unblocked_by_Risk_Manager"),

    /**
     * DEA_Blocked_by_Risk_Manager
     */
    DEA_BLOCKEDBY_RISK_MANAGER((short) 25, "DEA_Blocked_by_Risk_Manager"),

    /**
     * DEA_Unblocked_by_Risk_Manager
     */
    DEA_UNBLOCKEDBY_RISK_MANAGER((short) 26, "DEA_Unblocked_by_Risk_Manager"),

    /**
     * Logical_Access_Blocked_by_Risk_Manager
     */
    LOGICAL_ACCESS_BLOCKEDBY_RISK_MANAGER((short) 27, "Logical_Access_Blocked_by_Risk_Manager"),

    /**
     * Logical_Access_Unblocked_by_Risk_Manager
     */
    LOGICAL_ACCESS_UNBLOCKEDBY_RISK_MANAGER((short) 28, "Logical_Access_Unblocked_by_Risk_Manager"),

    /**
     * Order_Size_Limit_Activated_by_Risk_Manager
     */
    ORDER_SIZE_LIMIT_ACTIVATEDBY_RISK_MANAGER((short) 29, "Order_Size_Limit_Activated_by_Risk_Manager"),

    /**
     * Order_Size_Limit_Deactivated_by_Risk_Manager
     */
    ORDER_SIZE_LIMIT_DEACTIVATEDBY_RISK_MANAGER((short) 30, "Order_Size_Limit_Deactivated_by_Risk_Manager"),

    /**
     * OAL_Activated_for_a_Firm_by_Risk_Manager
     */
    OAL_ACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 31, "OAL_Activated_for_a_Firm_by_Risk_Manager"),

    /**
     * OAL_Deactivated_for_a_Firm_by_Risk_Manager
     */
    OAL_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 32, "OAL_Deactivated_for_a_Firm_by_Risk_Manager"),

    /**
     * OAL_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    OAL_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 33, "OAL_Activated_for_a_Logical_Access_by_Risk_Manager"),

    /**
     * OAL_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    OAL_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 34, "OAL_Deactivated_for_a_Logical_Access_by_Risk_Manager"),

    /**
     * MEP_Activated_by_Risk_Manager
     */
    MEP_ACTIVATEDBY_RISK_MANAGER((short) 35, "MEP_Activated_by_Risk_Manager"),

    /**
     * MEP_Deactivated_by_Risk_Manager
     */
    MEP_DEACTIVATEDBY_RISK_MANAGER((short) 36, "MEP_Deactivated_by_Risk_Manager"),

    /**
     * MEP_Action_Activated__Accept_only_actions_decreasing_position
     */
    MEP_ACTION_ACTIVATED_ACCEPTONLYACTIONSDECREASINGPOSITION((short) 37, "MEP_Action_Activated__Accept_only_actions_decreasing_position"),

    /**
     * MEP_Action_Activated__Incoming_requests_are_blocked
     */
    MEP_ACTION_ACTIVATED_INCOMINGREQUESTSAREBLOCKED((short) 38, "MEP_Action_Activated__Incoming_requests_are_blocked"),

    /**
     * MEP_Action_Activated__Book_purged_and_incoming_requests_blocked
     */
    MEP_ACTION_ACTIVATED_BOOKPURGEDANDINCOMINGREQUESTSBLOCKED((short) 39, "MEP_Action_Activated__Book_purged_and_incoming_requests_blocked"),

    /**
     * MEP_Action_Activated__No_Action__Alert_Only
     */
    MEP_ACTION_ACTIVATED_NO_ACTION_ALERT_ONLY((short) 40, "MEP_Action_Activated__No_Action__Alert_Only"),

    /**
     * No_Action_in_place
     */
    NO_ACTIONINPLACE((short) 41, "No_Action_in_place"),

    /**
     * UOR_Activated_for_a_Firm_by_Risk_Manager
     */
    UOR_ACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 42, "UOR_Activated_for_a_Firm_by_Risk_Manager"),

    /**
     * UOR_Deactivated_for_a_Firm_by_Risk_Manager
     */
    UOR_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 43, "UOR_Deactivated_for_a_Firm_by_Risk_Manager"),

    /**
     * UOR_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    UOR_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 44, "UOR_Activated_for_a_Logical_Access_by_Risk_Manager"),

    /**
     * UOR_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    UOR_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 45, "UOR_Deactivated_for_a_Logical_Access_by_Risk_Manager"),

    /**
     * OSL_Activated_for_a_Firm_by_Risk_Manager
     */
    OSL_ACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 46, "OSL_Activated_for_a_Firm_by_Risk_Manager"),

    /**
     * OSL_Deactivated_for_a_Firm_by_Risk_Manager
     */
    OSL_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER((short) 47, "OSL_Deactivated_for_a_Firm_by_Risk_Manager"),

    /**
     * OSL_Activated_for_a_Logical_Access_by_Risk_Manager
     */
    OSL_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 48, "OSL_Activated_for_a_Logical_Access_by_Risk_Manager"),

    /**
     * OSL_Deactivated_for_a_Logical_Access_by_Risk_Manager
     */
    OSL_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER((short) 49, "OSL_Deactivated_for_a_Logical_Access_by_Risk_Manager");

    private final short wire;

    private final String description;

    UserStatus(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<UserStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(TRADER_ALGO_SUSPENDED);
            case 2 -> Optional.of(TRADER_ALGO_SUSPENSION_CLEARED);
            case 3 -> Optional.of(TRADER_ALGO_KILLED);
            case 4 -> Optional.of(TRADER_ALGO_KILL_CLEARED);
            case 5 -> Optional.of(FIRM_SUSPENDED);
            case 6 -> Optional.of(FIRM_SUSPENSION_CLEARED);
            case 7 -> Optional.of(FIRM_KILLED);
            case 8 -> Optional.of(FIRM_KILL_CLEARED);
            case 9 -> Optional.of(DEA_SUSPENDED);
            case 10 -> Optional.of(DEA_SUSPENSION_CLEARED);
            case 11 -> Optional.of(DEA_KILLED);
            case 12 -> Optional.of(DEA_KILL_CLEARED);
            case 13 -> Optional.of(TRADER_ALGO_SUSPENDEDBY_RISK_MANAGER);
            case 14 -> Optional.of(TRADER_ALGO_UNSUSPENDEDBY_RISK_MANAGER);
            case 15 -> Optional.of(FIRM_SUSPENDEDBY_RISK_MANAGER);
            case 16 -> Optional.of(FIRM_UNSUSPENDEDBY_RISK_MANAGER);
            case 17 -> Optional.of(DEA_SUSPENDEDBY_RISK_MANAGER);
            case 18 -> Optional.of(DEA_UNSUSPENDEDBY_RISK_MANAGER);
            case 19 -> Optional.of(LOGICAL_ACCESS_SUSPENDEDBY_RISK_MANAGER);
            case 20 -> Optional.of(LOGICAL_ACCESS_UNSUSPENDEDBY_RISK_MANAGER);
            case 21 -> Optional.of(TRADER_ALGO_BLOCKEDBY_RISK_MANAGER);
            case 22 -> Optional.of(TRADER_ALGO_UNBLOCKEDBY_RISK_MANAGER);
            case 23 -> Optional.of(FIRM_BLOCKEDBY_RISK_MANAGER);
            case 24 -> Optional.of(FIRM_UNBLOCKEDBY_RISK_MANAGER);
            case 25 -> Optional.of(DEA_BLOCKEDBY_RISK_MANAGER);
            case 26 -> Optional.of(DEA_UNBLOCKEDBY_RISK_MANAGER);
            case 27 -> Optional.of(LOGICAL_ACCESS_BLOCKEDBY_RISK_MANAGER);
            case 28 -> Optional.of(LOGICAL_ACCESS_UNBLOCKEDBY_RISK_MANAGER);
            case 29 -> Optional.of(ORDER_SIZE_LIMIT_ACTIVATEDBY_RISK_MANAGER);
            case 30 -> Optional.of(ORDER_SIZE_LIMIT_DEACTIVATEDBY_RISK_MANAGER);
            case 31 -> Optional.of(OAL_ACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 32 -> Optional.of(OAL_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 33 -> Optional.of(OAL_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            case 34 -> Optional.of(OAL_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            case 35 -> Optional.of(MEP_ACTIVATEDBY_RISK_MANAGER);
            case 36 -> Optional.of(MEP_DEACTIVATEDBY_RISK_MANAGER);
            case 37 -> Optional.of(MEP_ACTION_ACTIVATED_ACCEPTONLYACTIONSDECREASINGPOSITION);
            case 38 -> Optional.of(MEP_ACTION_ACTIVATED_INCOMINGREQUESTSAREBLOCKED);
            case 39 -> Optional.of(MEP_ACTION_ACTIVATED_BOOKPURGEDANDINCOMINGREQUESTSBLOCKED);
            case 40 -> Optional.of(MEP_ACTION_ACTIVATED_NO_ACTION_ALERT_ONLY);
            case 41 -> Optional.of(NO_ACTIONINPLACE);
            case 42 -> Optional.of(UOR_ACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 43 -> Optional.of(UOR_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 44 -> Optional.of(UOR_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            case 45 -> Optional.of(UOR_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            case 46 -> Optional.of(OSL_ACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 47 -> Optional.of(OSL_DEACTIVATEDFORA_FIRMBY_RISK_MANAGER);
            case 48 -> Optional.of(OSL_ACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            case 49 -> Optional.of(OSL_DEACTIVATEDFORA_LOGICAL_ACCESSBY_RISK_MANAGER);
            default -> Optional.empty();
        };
    }
}
