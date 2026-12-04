package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * System change reason code for the cancellation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * Canceled By User Or Other User
     */
    CANCELED_BY_USER_OR_OTHER_USER((short) 1, "Canceled By User Or Other User"),

    /**
     * Trade
     */
    TRADE((short) 3, "Trade"),

    /**
     * Inactivate
     */
    INACTIVATE((short) 4, "Inactivate"),

    /**
     * Replaced By User
     */
    REPLACED_BY_USER((short) 5, "Replaced By User"),

    /**
     * New
     */
    NEW((short) 6, "New"),

    /**
     * Converted By System
     */
    CONVERTED_BY_SYSTEM((short) 8, "Converted By System"),

    /**
     * Canceled By System
     */
    CANCELED_BY_SYSTEM((short) 9, "Canceled By System"),

    /**
     * Canceled By Proxy
     */
    CANCELED_BY_PROXY((short) 10, "Canceled By Proxy"),

    /**
     * Bait Recalculated
     */
    BAIT_RECALCULATED((short) 11, "Bait Recalculated"),

    /**
     * Triggered By System
     */
    TRIGGERED_BY_SYSTEM((short) 12, "Triggered By System"),

    /**
     * Refreshed By System
     */
    REFRESHED_BY_SYSTEM((short) 13, "Refreshed By System"),

    /**
     * Canceled By System Limit Change
     */
    CANCELED_BY_SYSTEM_LIMIT_CHANGE((short) 15, "Canceled By System Limit Change"),

    /**
     * Linked Leg Canceled
     */
    LINKED_LEG_CANCELED((short) 17, "Linked Leg Canceled"),

    /**
     * Linked Leg Modified
     */
    LINKED_LEG_MODIFIED((short) 18, "Linked Leg Modified"),

    /**
     * Expired
     */
    EXPIRED((short) 19, "Expired"),

    /**
     * Canceled Due To Iss
     */
    CANCELED_DUE_TO_ISS((short) 20, "Canceled Due To Iss"),

    /**
     * Inactivated Due To Iss
     */
    INACTIVATED_DUE_TO_ISS((short) 21, "Inactivated Due To Iss"),

    /**
     * Inactivated Due To Purge
     */
    INACTIVATED_DUE_TO_PURGE((short) 23, "Inactivated Due To Purge"),

    /**
     * Inactivated Day Order
     */
    INACTIVATED_DAY_ORDER((short) 24, "Inactivated Day Order"),

    /**
     * Inactivated Due To Delist
     */
    INACTIVATED_DUE_TO_DELIST((short) 25, "Inactivated Due To Delist"),

    /**
     * Inactivated Due To Expiry
     */
    INACTIVATED_DUE_TO_EXPIRY((short) 26, "Inactivated Due To Expiry"),

    /**
     * Inactivated Due To Outside Limits
     */
    INACTIVATED_DUE_TO_OUTSIDE_LIMITS((short) 27, "Inactivated Due To Outside Limits"),

    /**
     * Transfer Of Ownership
     */
    TRANSFER_OF_OWNERSHIP((short) 28, "Transfer Of Ownership"),

    /**
     * New Inactive
     */
    NEW_INACTIVE((short) 29, "New Inactive"),

    /**
     * Reloaded
     */
    RELOADED((short) 30, "Reloaded"),

    /**
     * Reloaded Intraday
     */
    RELOADED_INTRADAY((short) 31, "Reloaded Intraday"),

    /**
     * Canceled After Auction
     */
    CANCELED_AFTER_AUCTION((short) 34, "Canceled After Auction"),

    /**
     * Inactivated Due To Outside Price Limits
     */
    INACTIVATED_DUE_TO_OUTSIDE_PRICE_LIMITS((short) 35, "Inactivated Due To Outside Price Limits"),

    /**
     * Activated Due To Outside Limits
     */
    ACTIVATED_DUE_TO_OUTSIDE_LIMITS((short) 36, "Activated Due To Outside Limits"),

    /**
     * Trigger On Session Order Triggered
     */
    TRIGGER_ON_SESSION_ORDER_TRIGGERED((short) 37, "Trigger On Session Order Triggered"),

    /**
     * Undisclosed Quantity Order Converted
     */
    UNDISCLOSED_QUANTITY_ORDER_CONVERTED((short) 39, "Undisclosed Quantity Order Converted"),

    /**
     * Inactivated Due To Order Value
     */
    INACTIVATED_DUE_TO_ORDER_VALUE((short) 40, "Inactivated Due To Order Value"),

    /**
     * Canceled By System Delta Protection
     */
    CANCELED_BY_SYSTEM_DELTA_PROTECTION((short) 41, "Canceled By System Delta Protection"),

    /**
     * Canceled By System Quantity Protection
     */
    CANCELED_BY_SYSTEM_QUANTITY_PROTECTION((short) 42, "Canceled By System Quantity Protection"),

    /**
     * Internal Crossing Delete
     */
    INTERNAL_CROSSING_DELETE((short) 43, "Internal Crossing Delete"),

    /**
     * Canceled Due To Participant Block On Market
     */
    CANCELED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET((short) 44, "Canceled Due To Participant Block On Market"),

    /**
     * Inactivated Due To Participant Block On Market
     */
    INACTIVATED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET((short) 45, "Inactivated Due To Participant Block On Market"),

    /**
     * Order Deleted Due To Smp
     */
    ORDER_DELETED_DUE_TO_SMP((short) 46, "Order Deleted Due To Smp"),

    /**
     * Cancelled Due To Connection Termination
     */
    CANCELLED_DUE_TO_CONNECTION_TERMINATION((short) 47, "Cancelled Due To Connection Termination"),

    /**
     * Paused
     */
    PAUSED((short) 52, "Paused"),

    /**
     * Activated Paused Order
     */
    ACTIVATED_PAUSED_ORDER((short) 53, "Activated Paused Order"),

    /**
     * Linked Leg Activated
     */
    LINKED_LEG_ACTIVATED((short) 56, "Linked Leg Activated"),

    /**
     * Deleted Ptrm Misc
     */
    DELETED_PTRM_MISC((short) 115, "Deleted Ptrm Misc"),

    /**
     * Deleted Ptrm User Limits Auto
     */
    DELETED_PTRM_USER_LIMITS_AUTO((short) 116, "Deleted Ptrm User Limits Auto"),

    /**
     * Deleted Ptrm User Limits Manual
     */
    DELETED_PTRM_USER_LIMITS_MANUAL((short) 117, "Deleted Ptrm User Limits Manual"),

    /**
     * Deleted Ptrm Market Limits
     */
    DELETED_PTRM_MARKET_LIMITS((short) 118, "Deleted Ptrm Market Limits"),

    /**
     * Deleted Ptrm Investor Limits
     */
    DELETED_PTRM_INVESTOR_LIMITS((short) 119, "Deleted Ptrm Investor Limits"),

    /**
     * Deleted Ptrm Margin Breach
     */
    DELETED_PTRM_MARGIN_BREACH((short) 120, "Deleted Ptrm Margin Breach"),

    /**
     * Deleted Ptrm Participant Suspension
     */
    DELETED_PTRM_PARTICIPANT_SUSPENSION((short) 121, "Deleted Ptrm Participant Suspension"),

    /**
     * Deleted Ptrm Mra Suspension
     */
    DELETED_PTRM_MRA_SUSPENSION((short) 122, "Deleted Ptrm Mra Suspension"),

    /**
     * Deleted Ptrm Mca Suspension
     */
    DELETED_PTRM_MCA_SUSPENSION((short) 123, "Deleted Ptrm Mca Suspension"),

    /**
     * Deleted Ptrm Ta Suspension
     */
    DELETED_PTRM_TA_SUSPENSION((short) 124, "Deleted Ptrm Ta Suspension"),

    /**
     * Canceled By Ptrm Suspension Product Due To Investor Position Value Limit
     */
    CANCELED_BY_PTRM_SUSPENSION_PRODUCT_DUE_TO_INVESTOR_POSITION_VALUE_LIMIT((short) 125, "Canceled By Ptrm Suspension Product Due To Investor Position Value Limit");

    private final short wire;

    private final String description;

    Reason(short wire, String description) {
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
    public static Optional<Reason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CANCELED_BY_USER_OR_OTHER_USER);
            case 3 -> Optional.of(TRADE);
            case 4 -> Optional.of(INACTIVATE);
            case 5 -> Optional.of(REPLACED_BY_USER);
            case 6 -> Optional.of(NEW);
            case 8 -> Optional.of(CONVERTED_BY_SYSTEM);
            case 9 -> Optional.of(CANCELED_BY_SYSTEM);
            case 10 -> Optional.of(CANCELED_BY_PROXY);
            case 11 -> Optional.of(BAIT_RECALCULATED);
            case 12 -> Optional.of(TRIGGERED_BY_SYSTEM);
            case 13 -> Optional.of(REFRESHED_BY_SYSTEM);
            case 15 -> Optional.of(CANCELED_BY_SYSTEM_LIMIT_CHANGE);
            case 17 -> Optional.of(LINKED_LEG_CANCELED);
            case 18 -> Optional.of(LINKED_LEG_MODIFIED);
            case 19 -> Optional.of(EXPIRED);
            case 20 -> Optional.of(CANCELED_DUE_TO_ISS);
            case 21 -> Optional.of(INACTIVATED_DUE_TO_ISS);
            case 23 -> Optional.of(INACTIVATED_DUE_TO_PURGE);
            case 24 -> Optional.of(INACTIVATED_DAY_ORDER);
            case 25 -> Optional.of(INACTIVATED_DUE_TO_DELIST);
            case 26 -> Optional.of(INACTIVATED_DUE_TO_EXPIRY);
            case 27 -> Optional.of(INACTIVATED_DUE_TO_OUTSIDE_LIMITS);
            case 28 -> Optional.of(TRANSFER_OF_OWNERSHIP);
            case 29 -> Optional.of(NEW_INACTIVE);
            case 30 -> Optional.of(RELOADED);
            case 31 -> Optional.of(RELOADED_INTRADAY);
            case 34 -> Optional.of(CANCELED_AFTER_AUCTION);
            case 35 -> Optional.of(INACTIVATED_DUE_TO_OUTSIDE_PRICE_LIMITS);
            case 36 -> Optional.of(ACTIVATED_DUE_TO_OUTSIDE_LIMITS);
            case 37 -> Optional.of(TRIGGER_ON_SESSION_ORDER_TRIGGERED);
            case 39 -> Optional.of(UNDISCLOSED_QUANTITY_ORDER_CONVERTED);
            case 40 -> Optional.of(INACTIVATED_DUE_TO_ORDER_VALUE);
            case 41 -> Optional.of(CANCELED_BY_SYSTEM_DELTA_PROTECTION);
            case 42 -> Optional.of(CANCELED_BY_SYSTEM_QUANTITY_PROTECTION);
            case 43 -> Optional.of(INTERNAL_CROSSING_DELETE);
            case 44 -> Optional.of(CANCELED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET);
            case 45 -> Optional.of(INACTIVATED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET);
            case 46 -> Optional.of(ORDER_DELETED_DUE_TO_SMP);
            case 47 -> Optional.of(CANCELLED_DUE_TO_CONNECTION_TERMINATION);
            case 52 -> Optional.of(PAUSED);
            case 53 -> Optional.of(ACTIVATED_PAUSED_ORDER);
            case 56 -> Optional.of(LINKED_LEG_ACTIVATED);
            case 115 -> Optional.of(DELETED_PTRM_MISC);
            case 116 -> Optional.of(DELETED_PTRM_USER_LIMITS_AUTO);
            case 117 -> Optional.of(DELETED_PTRM_USER_LIMITS_MANUAL);
            case 118 -> Optional.of(DELETED_PTRM_MARKET_LIMITS);
            case 119 -> Optional.of(DELETED_PTRM_INVESTOR_LIMITS);
            case 120 -> Optional.of(DELETED_PTRM_MARGIN_BREACH);
            case 121 -> Optional.of(DELETED_PTRM_PARTICIPANT_SUSPENSION);
            case 122 -> Optional.of(DELETED_PTRM_MRA_SUSPENSION);
            case 123 -> Optional.of(DELETED_PTRM_MCA_SUSPENSION);
            case 124 -> Optional.of(DELETED_PTRM_TA_SUSPENSION);
            case 125 -> Optional.of(CANCELED_BY_PTRM_SUSPENSION_PRODUCT_DUE_TO_INVESTOR_POSITION_VALUE_LIMIT);
            default -> Optional.empty();
        };
    }
}
