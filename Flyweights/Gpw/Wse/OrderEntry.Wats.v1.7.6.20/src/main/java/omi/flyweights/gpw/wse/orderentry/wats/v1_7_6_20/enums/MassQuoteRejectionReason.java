package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Reason for rejecting the given mass quote order
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassQuoteRejectionReason {

    /**
     * Not applicable
     */
    NA(1),

    /**
     * Exchange closed
     */
    EXCHANGE_CLOSED(2),

    /**
     * Other
     */
    OTHER(99),

    /**
     * Invalid execution trader
     */
    INVALID_EXECUTION_TRADER(1005),

    /**
     * Invalid decision maker
     */
    INVALID_DECISION_MAKER(1006),

    /**
     * Invalid client
     */
    INVALID_CLIENT_ID(1007),

    /**
     * Invalid Party Role Qualifier for Client Id Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID(1008),

    /**
     * Invalid Party Role Qualifier for Executing Trader Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER(1009),

    /**
     * Invalid Party Role Qualifier for Investment Decision Maker Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER(1010),

    /**
     * Missing OrderOrigination for sponsored access connection
     */
    MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION(1055),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061),

    /**
     * Invalid PartyID (448) for Client ID
     */
    INVALID_PARTY_ID_FOR_CLIENT_ID(1070),

    /**
     * Invalid PartyID (448) for Executing Trader
     */
    INVALID_PARTY_ID_FOR_EXECUTING_TRADER(1071),

    /**
     * Invalid PartyID (448) for Investment Decision Maker
     */
    INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER(1072),

    /**
     * Invalid PartyRoleQualifier (2376) for PartyID (448)
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID(1075),

    /**
     * Missing ClearingMemberCode
     */
    MISSING_CLEARING_MEMBER_CODE(1076),

    /**
     * Forbidden ClearingMemberCode
     */
    FORBIDDEN_CLEARING_MEMBER_CODE(1077),

    /**
     * Invalid Client ID for sponsored connection
     */
    INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION(1078),

    /**
     * Forbidden OrderCapacity value for sponsored connection
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION(1080),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085),

    /**
     * Multiple quotes for the same instrument within Mass Quote message
     */
    DUPLICATE_INSTRUMENT(1202),

    /**
     * Invalid quotes count value
     */
    INVALID_QUOTES_COUNT(1204),

    /**
     * Forbidden OrderCapacity (528) value for Mass Quote
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE(1210),

    /**
     * LiquidityProvisionActivity flag (within mifidFields.flags) in binary Mass Quote meesage must be always set to 1
     */
    LIQUIDITY_PROVISION_ACTIVITY_FLAG_NOT_SET_FOR_MASS_QUOTE(1212);

    private static final MassQuoteRejectionReason[] VALUES = values();

    private final int wire;

    MassQuoteRejectionReason(int wire) {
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
    public static MassQuoteRejectionReason get(int wire) {
        for (MassQuoteRejectionReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
