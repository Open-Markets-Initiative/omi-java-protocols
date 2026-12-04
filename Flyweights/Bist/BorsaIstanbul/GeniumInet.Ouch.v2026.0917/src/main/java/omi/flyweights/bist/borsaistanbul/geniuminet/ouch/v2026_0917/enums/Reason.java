package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

/**
 * System change reason code for the cancellation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * Canceled By User Or Other User
     */
    CANCELED_BY_USER_OR_OTHER_USER((short) 1),

    /**
     * Trade
     */
    TRADE((short) 3),

    /**
     * Inactivate
     */
    INACTIVATE((short) 4),

    /**
     * Replaced By User
     */
    REPLACED_BY_USER((short) 5),

    /**
     * New
     */
    NEW((short) 6),

    /**
     * Converted By System
     */
    CONVERTED_BY_SYSTEM((short) 8),

    /**
     * Canceled By System
     */
    CANCELED_BY_SYSTEM((short) 9),

    /**
     * Canceled By Proxy
     */
    CANCELED_BY_PROXY((short) 10),

    /**
     * Bait Recalculated
     */
    BAIT_RECALCULATED((short) 11),

    /**
     * Triggered By System
     */
    TRIGGERED_BY_SYSTEM((short) 12),

    /**
     * Refreshed By System
     */
    REFRESHED_BY_SYSTEM((short) 13),

    /**
     * Canceled By System Limit Change
     */
    CANCELED_BY_SYSTEM_LIMIT_CHANGE((short) 15),

    /**
     * Linked Leg Canceled
     */
    LINKED_LEG_CANCELED((short) 17),

    /**
     * Linked Leg Modified
     */
    LINKED_LEG_MODIFIED((short) 18),

    /**
     * Expired
     */
    EXPIRED((short) 19),

    /**
     * Canceled Due To Iss
     */
    CANCELED_DUE_TO_ISS((short) 20),

    /**
     * Inactivated Due To Iss
     */
    INACTIVATED_DUE_TO_ISS((short) 21),

    /**
     * Inactivated Due To Purge
     */
    INACTIVATED_DUE_TO_PURGE((short) 23),

    /**
     * Inactivated Day Order
     */
    INACTIVATED_DAY_ORDER((short) 24),

    /**
     * Inactivated Due To Delist
     */
    INACTIVATED_DUE_TO_DELIST((short) 25),

    /**
     * Inactivated Due To Expiry
     */
    INACTIVATED_DUE_TO_EXPIRY((short) 26),

    /**
     * Inactivated Due To Outside Limits
     */
    INACTIVATED_DUE_TO_OUTSIDE_LIMITS((short) 27),

    /**
     * Transfer Of Ownership
     */
    TRANSFER_OF_OWNERSHIP((short) 28),

    /**
     * New Inactive
     */
    NEW_INACTIVE((short) 29),

    /**
     * Reloaded
     */
    RELOADED((short) 30),

    /**
     * Reloaded Intraday
     */
    RELOADED_INTRADAY((short) 31),

    /**
     * Canceled After Auction
     */
    CANCELED_AFTER_AUCTION((short) 34),

    /**
     * Inactivated Due To Outside Price Limits
     */
    INACTIVATED_DUE_TO_OUTSIDE_PRICE_LIMITS((short) 35),

    /**
     * Activated Due To Outside Limits
     */
    ACTIVATED_DUE_TO_OUTSIDE_LIMITS((short) 36),

    /**
     * Trigger On Session Order Triggered
     */
    TRIGGER_ON_SESSION_ORDER_TRIGGERED((short) 37),

    /**
     * Undisclosed Quantity Order Converted
     */
    UNDISCLOSED_QUANTITY_ORDER_CONVERTED((short) 39),

    /**
     * Inactivated Due To Order Value
     */
    INACTIVATED_DUE_TO_ORDER_VALUE((short) 40),

    /**
     * Canceled By System Delta Protection
     */
    CANCELED_BY_SYSTEM_DELTA_PROTECTION((short) 41),

    /**
     * Canceled By System Quantity Protection
     */
    CANCELED_BY_SYSTEM_QUANTITY_PROTECTION((short) 42),

    /**
     * Internal Crossing Delete
     */
    INTERNAL_CROSSING_DELETE((short) 43),

    /**
     * Canceled Due To Participant Block On Market
     */
    CANCELED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET((short) 44),

    /**
     * Inactivated Due To Participant Block On Market
     */
    INACTIVATED_DUE_TO_PARTICIPANT_BLOCK_ON_MARKET((short) 45),

    /**
     * Order Deleted Due To Smp
     */
    ORDER_DELETED_DUE_TO_SMP((short) 46),

    /**
     * Cancelled Due To Connection Termination
     */
    CANCELLED_DUE_TO_CONNECTION_TERMINATION((short) 47),

    /**
     * Paused
     */
    PAUSED((short) 52),

    /**
     * Activated Paused Order
     */
    ACTIVATED_PAUSED_ORDER((short) 53),

    /**
     * Linked Leg Activated
     */
    LINKED_LEG_ACTIVATED((short) 56),

    /**
     * Deleted Ptrm Misc
     */
    DELETED_PTRM_MISC((short) 115),

    /**
     * Deleted Ptrm User Limits Auto
     */
    DELETED_PTRM_USER_LIMITS_AUTO((short) 116),

    /**
     * Deleted Ptrm User Limits Manual
     */
    DELETED_PTRM_USER_LIMITS_MANUAL((short) 117),

    /**
     * Deleted Ptrm Market Limits
     */
    DELETED_PTRM_MARKET_LIMITS((short) 118),

    /**
     * Deleted Ptrm Investor Limits
     */
    DELETED_PTRM_INVESTOR_LIMITS((short) 119),

    /**
     * Deleted Ptrm Margin Breach
     */
    DELETED_PTRM_MARGIN_BREACH((short) 120),

    /**
     * Deleted Ptrm Participant Suspension
     */
    DELETED_PTRM_PARTICIPANT_SUSPENSION((short) 121),

    /**
     * Deleted Ptrm Mra Suspension
     */
    DELETED_PTRM_MRA_SUSPENSION((short) 122),

    /**
     * Deleted Ptrm Mca Suspension
     */
    DELETED_PTRM_MCA_SUSPENSION((short) 123),

    /**
     * Deleted Ptrm Ta Suspension
     */
    DELETED_PTRM_TA_SUSPENSION((short) 124),

    /**
     * Canceled By Ptrm Suspension Product Due To Investor Position Value Limit
     */
    CANCELED_BY_PTRM_SUSPENSION_PRODUCT_DUE_TO_INVESTOR_POSITION_VALUE_LIMIT((short) 125);

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Reason(short wire) {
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
    public static Reason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
