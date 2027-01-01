package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Cancel reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Individual order cancel
     */
    SAPPHIRE_HELP_DESK_INITIATED_CANCEL('B'),

    /**
     * Auto Replace Order Canceled Due To Reject Of The Replacement Request
     */
    AUTO_REPLACE_ORDER_CANCELED_DUE_TO_REJECT_OF_THE_REPLACEMENT_REQUEST('G'),

    /**
     * Only applicable to Complex Binary Orders
     */
    COMPLEX_STRATEGY_LEG_HAS_WIDE_MBBO('K'),

    /**
     * Price Protection Canceled
     */
    PRICE_PROTECTION_CANCELED('A'),

    /**
     * Cancel Of Resting Order Crossed By Opposite Side Order Of Same Mpid Or Firm
     */
    CANCEL_OF_RESTING_ORDER_CROSSED_BY_OPPOSITE_SIDE_ORDER_OF_SAME_MPID_OR_FIRM('C'),

    /**
     * Luld Canceled
     */
    LULD_CANCELED('D'),

    /**
     * Only applicable to IOC Complex Binary Order
     */
    STRATEGY_IS_NOT_OPEN_FOR_TRADING('E'),

    /**
     * Standard Order Is Canceled As A Result Of Cancel Replace Request
     */
    STANDARD_ORDER_IS_CANCELED_AS_A_RESULT_OF_CANCEL_REPLACE_REQUEST('J'),

    /**
     * Cancel For Unexecuted Part Of Order
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_ORDER('S'),

    /**
     * Canceled Due To Single Side Liquidity Protection Trigger
     */
    CANCELED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_TRIGGER('Q'),

    /**
     * Standard Order Canceled Due To Replace Request While Blocked By Slap Protection
     */
    STANDARD_ORDER_CANCELED_DUE_TO_REPLACE_REQUEST_WHILE_BLOCKED_BY_SLAP_PROTECTION('I'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
