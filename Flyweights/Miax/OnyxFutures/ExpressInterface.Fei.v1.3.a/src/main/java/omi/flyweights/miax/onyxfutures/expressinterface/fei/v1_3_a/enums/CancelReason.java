package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Min Quantity Not Satisfied Or Fok Min Quantity Not Satisfied
     */
    MIN_QUANTITY_NOT_SATISFIED_OR_FOK_MIN_QUANTITY_NOT_SATISFIED('A'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('B'),

    /**
     * Time In Force Canceled
     */
    TIME_IN_FORCE_CANCELED('C'),

    /**
     * Auto Cancel On Disconnect Acod
     */
    AUTO_CANCEL_ON_DISCONNECT_ACOD('D'),

    /**
     * Breached Daily Trading Price Range
     */
    BREACHED_DAILY_TRADING_PRICE_RANGE('E'),

    /**
     * Auto Cancel On System Failure Acosf
     */
    AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF('F'),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('G'),

    /**
     * Canceled By Helpdesk Or Over Miax Member Firm Portal
     */
    CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('H'),

    /**
     * Gtcgtd Customer Order Introduction For Regulated Account
     */
    GTCGTD_CUSTOMER_ORDER_INTRODUCTION_FOR_REGULATED_ACCOUNT('I'),

    /**
     * Mass Cancel Mpid Or Product Group Product Type By User
     */
    MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_USER('J'),

    /**
     * Mass Cancel Mpid Or Product Group Product Type By Helpdesk Or Over Miax Member Firm Portal
     */
    MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('K'),

    /**
     * Mass Cancel Session By User
     */
    MASS_CANCEL_SESSION_BY_USER('L'),

    /**
     * Mass Cancel Session By Helpdesk Or Over Miax Member Firm Portal
     */
    MASS_CANCEL_SESSION_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('M'),

    /**
     * Crossing Strategy Match Price Range Smpr
     */
    CROSSING_STRATEGY_MATCH_PRICE_RANGE_SMPR('N'),

    /**
     * Crm Protection
     */
    CRM_PROTECTION('O'),

    /**
     * Drop Copy Acodacosf Event
     */
    DROP_COPY_ACODACOSF_EVENT('P'),

    /**
     * Marketable Order Outside Strategy Match Price Range Smpr
     */
    MARKETABLE_ORDER_OUTSIDE_STRATEGY_MATCH_PRICE_RANGE_SMPR('Q'),

    /**
     * Gtcgtd Order Introduction Breached Per Order Risk Metrics
     */
    GTCGTD_ORDER_INTRODUCTION_BREACHED_PER_ORDER_RISK_METRICS('R'),

    /**
     * Gtcgtd Firm Order Introduction For Segregated Account
     */
    GTCGTD_FIRM_ORDER_INTRODUCTION_FOR_SEGREGATED_ACCOUNT('S'),

    /**
     * Order Not Allowed When Eth Clearing Not Enabled
     */
    ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED('T'),

    /**
     * Canceled By User Through Order Entry Session
     */
    CANCELED_BY_USER_THROUGH_ORDER_ENTRY_SESSION('U'),

    /**
     * Canceled By User Through A Session Other Than The Order Entry Session
     */
    CANCELED_BY_USER_THROUGH_A_SESSION_OTHER_THAN_THE_ORDER_ENTRY_SESSION('V'),

    /**
     * Stop Order No Longer Valid
     */
    STOP_ORDER_NO_LONGER_VALID('W'),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_NEWEST_INSTRUCTION('1'),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_OLDEST_INSTRUCTION('2'),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_BOTH_INSTRUCTION('3'),

    /**
     * Full/Partial cancel due to Self-Trade Protection
     */
    DECREMENT_AND_CANCEL_INSTRUCTION('4'),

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
