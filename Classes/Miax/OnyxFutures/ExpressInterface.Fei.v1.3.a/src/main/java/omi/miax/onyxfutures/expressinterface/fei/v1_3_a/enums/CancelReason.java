package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Min Quantity Not Satisfied Or Fok Min Quantity Not Satisfied
     */
    MIN_QUANTITY_NOT_SATISFIED_OR_FOK_MIN_QUANTITY_NOT_SATISFIED('A', "Min Quantity Not Satisfied Or Fok Min Quantity Not Satisfied"),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE('B', "Reserved For Future Use"),

    /**
     * Time In Force Canceled
     */
    TIME_IN_FORCE_CANCELED('C', "Time In Force Canceled"),

    /**
     * Auto Cancel On Disconnect Acod
     */
    AUTO_CANCEL_ON_DISCONNECT_ACOD('D', "Auto Cancel On Disconnect Acod"),

    /**
     * Breached Daily Trading Price Range
     */
    BREACHED_DAILY_TRADING_PRICE_RANGE('E', "Breached Daily Trading Price Range"),

    /**
     * Auto Cancel On System Failure Acosf
     */
    AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF('F', "Auto Cancel On System Failure Acosf"),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('G', "Trading Collar Protection"),

    /**
     * Canceled By Helpdesk Or Over Miax Member Firm Portal
     */
    CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('H', "Canceled By Helpdesk Or Over Miax Member Firm Portal"),

    /**
     * Gtcgtd Customer Order Introduction For Regulated Account
     */
    GTCGTD_CUSTOMER_ORDER_INTRODUCTION_FOR_REGULATED_ACCOUNT('I', "Gtcgtd Customer Order Introduction For Regulated Account"),

    /**
     * Mass Cancel Mpid Or Product Group Product Type By User
     */
    MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_USER('J', "Mass Cancel Mpid Or Product Group Product Type By User"),

    /**
     * Mass Cancel Mpid Or Product Group Product Type By Helpdesk Or Over Miax Member Firm Portal
     */
    MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('K', "Mass Cancel Mpid Or Product Group Product Type By Helpdesk Or Over Miax Member Firm Portal"),

    /**
     * Mass Cancel Session By User
     */
    MASS_CANCEL_SESSION_BY_USER('L', "Mass Cancel Session By User"),

    /**
     * Mass Cancel Session By Helpdesk Or Over Miax Member Firm Portal
     */
    MASS_CANCEL_SESSION_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL('M', "Mass Cancel Session By Helpdesk Or Over Miax Member Firm Portal"),

    /**
     * Crossing Strategy Match Price Range Smpr
     */
    CROSSING_STRATEGY_MATCH_PRICE_RANGE_SMPR('N', "Crossing Strategy Match Price Range Smpr"),

    /**
     * Crm Protection
     */
    CRM_PROTECTION('O', "Crm Protection"),

    /**
     * Drop Copy Acodacosf Event
     */
    DROP_COPY_ACODACOSF_EVENT('P', "Drop Copy Acodacosf Event"),

    /**
     * Marketable Order Outside Strategy Match Price Range Smpr
     */
    MARKETABLE_ORDER_OUTSIDE_STRATEGY_MATCH_PRICE_RANGE_SMPR('Q', "Marketable Order Outside Strategy Match Price Range Smpr"),

    /**
     * Gtcgtd Order Introduction Breached Per Order Risk Metrics
     */
    GTCGTD_ORDER_INTRODUCTION_BREACHED_PER_ORDER_RISK_METRICS('R', "Gtcgtd Order Introduction Breached Per Order Risk Metrics"),

    /**
     * Gtcgtd Firm Order Introduction For Segregated Account
     */
    GTCGTD_FIRM_ORDER_INTRODUCTION_FOR_SEGREGATED_ACCOUNT('S', "Gtcgtd Firm Order Introduction For Segregated Account"),

    /**
     * Order Not Allowed When Eth Clearing Not Enabled
     */
    ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED('T', "Order Not Allowed When Eth Clearing Not Enabled"),

    /**
     * Canceled By User Through Order Entry Session
     */
    CANCELED_BY_USER_THROUGH_ORDER_ENTRY_SESSION('U', "Canceled By User Through Order Entry Session"),

    /**
     * Canceled By User Through A Session Other Than The Order Entry Session
     */
    CANCELED_BY_USER_THROUGH_A_SESSION_OTHER_THAN_THE_ORDER_ENTRY_SESSION('V', "Canceled By User Through A Session Other Than The Order Entry Session"),

    /**
     * Stop Order No Longer Valid
     */
    STOP_ORDER_NO_LONGER_VALID('W', "Stop Order No Longer Valid"),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_NEWEST_INSTRUCTION('1', "Full cancel due to Self-Trade Protection"),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_OLDEST_INSTRUCTION('2', "Full cancel due to Self-Trade Protection"),

    /**
     * Full cancel due to Self-Trade Protection
     */
    CANCEL_BOTH_INSTRUCTION('3', "Full cancel due to Self-Trade Protection"),

    /**
     * Full/Partial cancel due to Self-Trade Protection
     */
    DECREMENT_AND_CANCEL_INSTRUCTION('4', "Full/Partial cancel due to Self-Trade Protection"),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z', "Undefined Reason"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    CancelReason(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<CancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(MIN_QUANTITY_NOT_SATISFIED_OR_FOK_MIN_QUANTITY_NOT_SATISFIED);
            case 'B' -> Optional.of(RESERVED_FOR_FUTURE_USE);
            case 'C' -> Optional.of(TIME_IN_FORCE_CANCELED);
            case 'D' -> Optional.of(AUTO_CANCEL_ON_DISCONNECT_ACOD);
            case 'E' -> Optional.of(BREACHED_DAILY_TRADING_PRICE_RANGE);
            case 'F' -> Optional.of(AUTO_CANCEL_ON_SYSTEM_FAILURE_ACOSF);
            case 'G' -> Optional.of(TRADING_COLLAR_PROTECTION);
            case 'H' -> Optional.of(CANCELED_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL);
            case 'I' -> Optional.of(GTCGTD_CUSTOMER_ORDER_INTRODUCTION_FOR_REGULATED_ACCOUNT);
            case 'J' -> Optional.of(MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_USER);
            case 'K' -> Optional.of(MASS_CANCEL_MPID_OR_PRODUCT_GROUP_PRODUCT_TYPE_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL);
            case 'L' -> Optional.of(MASS_CANCEL_SESSION_BY_USER);
            case 'M' -> Optional.of(MASS_CANCEL_SESSION_BY_HELPDESK_OR_OVER_MIAX_MEMBER_FIRM_PORTAL);
            case 'N' -> Optional.of(CROSSING_STRATEGY_MATCH_PRICE_RANGE_SMPR);
            case 'O' -> Optional.of(CRM_PROTECTION);
            case 'P' -> Optional.of(DROP_COPY_ACODACOSF_EVENT);
            case 'Q' -> Optional.of(MARKETABLE_ORDER_OUTSIDE_STRATEGY_MATCH_PRICE_RANGE_SMPR);
            case 'R' -> Optional.of(GTCGTD_ORDER_INTRODUCTION_BREACHED_PER_ORDER_RISK_METRICS);
            case 'S' -> Optional.of(GTCGTD_FIRM_ORDER_INTRODUCTION_FOR_SEGREGATED_ACCOUNT);
            case 'T' -> Optional.of(ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED);
            case 'U' -> Optional.of(CANCELED_BY_USER_THROUGH_ORDER_ENTRY_SESSION);
            case 'V' -> Optional.of(CANCELED_BY_USER_THROUGH_A_SESSION_OTHER_THAN_THE_ORDER_ENTRY_SESSION);
            case 'W' -> Optional.of(STOP_ORDER_NO_LONGER_VALID);
            case '1' -> Optional.of(CANCEL_NEWEST_INSTRUCTION);
            case '2' -> Optional.of(CANCEL_OLDEST_INSTRUCTION);
            case '3' -> Optional.of(CANCEL_BOTH_INSTRUCTION);
            case '4' -> Optional.of(DECREMENT_AND_CANCEL_INSTRUCTION);
            case 'Z' -> Optional.of(UNDEFINED_REASON);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
