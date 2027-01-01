package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

/**
 * scheduledEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ScheduledEvent {

    /**
     * Cancel_Previously_Scheduled_Event
     */
    CANCEL_PREVIOUSLY_SCHEDULED_EVENT((short) 0),

    /**
     * Reopening
     */
    REOPENING((short) 1),

    /**
     * Resumption_of_trading
     */
    RESUMPTION_OF_TRADING((short) 3),

    /**
     * Closed
     */
    CLOSED((short) 4),

    /**
     * Expiry
     */
    EXPIRY((short) 5),

    /**
     * Wholesale_Large_in_Scale_LiS_trades_open_extension
     */
    WHOLESALE_LARGE_IN_SCALE_LIS_TRADES_OPEN_EXTENSION((short) 6),

    /**
     * Wholesale_Basis_trades_open_extension
     */
    WHOLESALE_BASIS_TRADES_OPEN_EXTENSION((short) 7),

    /**
     * Wholesale_Against_Actuals_trades_open_extension
     */
    WHOLESALE_AGAINST_ACTUALS_TRADES_OPEN_EXTENSION((short) 8),

    /**
     * Wholesale_Large_in_Scale_LiS_Package_trades_open_extension
     */
    WHOLESALE_LARGE_IN_SCALE_LIS_PACKAGE_TRADES_OPEN_EXTENSION((short) 9),

    /**
     * Wholesale_Exchange_For_Swaps_trades_open_extension
     */
    WHOLESALE_EXCHANGE_FOR_SWAPS_TRADES_OPEN_EXTENSION((short) 10),

    /**
     * Wholesale_Trades_Open_Extension
     */
    WHOLESALE_TRADES_OPEN_EXTENSION((short) 11),

    /**
     * Suspension
     */
    SUSPENSION((short) 12),

    /**
     * Collars_Normal
     */
    COLLARS_NORMAL((short) 13),

    /**
     * Collars_Wide
     */
    COLLARS_WIDE((short) 14),

    /**
     * Pre_Expiry
     */
    PRE_EXPIRY((short) 15),

    /**
     * Closing_Price
     */
    CLOSING_PRICE((short) 16),

    /**
     * End_of_Trading
     */
    END_OF_TRADING((short) 17),

    /**
     * Order_EntryCancelModify_Enabled
     */
    ORDER_ENTRY_CANCEL_MODIFY_ENABLED((short) 18),

    /**
     * Order_EntryCancelModify_Disabled
     */
    ORDER_ENTRY_CANCEL_MODIFY_DISABLED((short) 19),

    /**
     * Order_Cancel_Only
     */
    ORDER_CANCEL_ONLY((short) 20),

    /**
     * Restricted_Trading
     */
    RESTRICTED_TRADING((short) 21),

    /**
     * scheduledEvent
     */
    NO_VALUE((short) 255);

    private static final ScheduledEvent[] BY_WIRE = new ScheduledEvent[256];

    static {
        for (ScheduledEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ScheduledEvent(short wire) {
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
    public static ScheduledEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
