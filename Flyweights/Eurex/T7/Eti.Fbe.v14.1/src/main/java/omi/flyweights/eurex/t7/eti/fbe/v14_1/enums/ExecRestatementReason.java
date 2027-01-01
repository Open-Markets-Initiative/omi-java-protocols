package omi.flyweights.eurex.t7.eti.fbe.v14_1.enums;

/**
 * Defines the ExecRestatementReason values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * Order book restatement
     */
    ORDER_BOOK_RESTATEMENT(1),

    /**
     * Order add accepted
     */
    ORDER_ADDED(101),

    /**
     * Order modify accepted
     */
    ORDER_MODIFIED(102),

    /**
     * Order delete accepted
     */
    ORDER_CANCELLED(103),

    /**
     * IOC Order accepted
     */
    IOC_ORDER_CANCELLED(105),

    /**
     * FOK Order accepted
     */
    FOK_ORDER_CANCELLED(107),

    /**
     * Book Order executed
     */
    BOOK_ORDER_EXECUTED(108),

    /**
     * Order has been changed to IOC
     */
    CHANGED_TO_IOC(114),

    /**
     * Member has been disabled
     */
    MEMBER_DISABLE(117),

    /**
     * Instrument State Change
     */
    INSTRUMENT_STATE_CHANGE(122),

    /**
     * Market Order triggered and executed
     */
    MARKET_ORDER_TRIGGERED(135),

    /**
     * Closing Auction Order has been activated
     */
    CAO_ORDER_ACTIVATED(149),

    /**
     * Closing Auction Order has been inactivated
     */
    CAO_ORDER_INACTIVATED(150),

    /**
     * Opening Auction Order has been activated
     */
    OAO_ORDER_ACTIVATED(151),

    /**
     * Opening Auction Order has been inactivated
     */
    OAO_ORDER_INACTIVATED(152),

    /**
     * Any Auction Order has been activated
     */
    AAO_ORDER_ACTIVATED(153),

    /**
     * Any Auction Order has been inactivated
     */
    AAO_ORDER_INACTIVATED(154),

    /**
     * One-cancels-the-other Order has been triggered
     */
    OCO_ORDER_TRIGGERED(164),

    /**
     * Stop Order has been triggered
     */
    STOP_ORDER_TRIGGERED(172),

    /**
     * Ownership Changed
     */
    OWNERSHIP_CHANGED(181),

    /**
     * Pending order deletion
     */
    ORDER_CANCELLATION_PENDING(197),

    /**
     * Pending order cancellation processed (end of FREEZE state)
     */
    PENDING_CANCELLATION_EXECUTED(199),

    /**
     * Book or Cancel Order accepted
     */
    BOC_ORDER_CANCELLED(212),

    /**
     * Panic Cancel
     */
    PANIC_CANCEL(261),

    /**
     * Market Order uncrossing
     */
    MARKET_ORDER_UNCROSSING(302),

    /**
     * CLIP execution after improvement period
     */
    CLIP_EXECUTION(340),

    /**
     * CLIP Request deleted by arrangement time out
     */
    CLIP_ARRANGEMENT_TIME_OUT(343),

    /**
     * CLIP Request deleted by arrangement validation
     */
    CLIP_ARRANGEMENT_VALIDATION(344),

    /**
     * Cross order added
     */
    CROSS_ORDER_ADDED(346),

    /**
     * Cross order cancelled
     */
    CROSS_ORDER_CANCELLED(347),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final ExecRestatementReason[] VALUES = values();

    private final int wire;

    ExecRestatementReason(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExecRestatementReason get(int wire) {
        for (ExecRestatementReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
