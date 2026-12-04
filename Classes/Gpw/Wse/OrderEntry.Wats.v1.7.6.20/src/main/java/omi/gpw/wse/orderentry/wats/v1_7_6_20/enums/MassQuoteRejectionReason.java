package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Reason for rejecting the given mass quote order
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MassQuoteRejectionReason {

    /**
     * Not applicable
     */
    NA(1, "Not applicable"),

    /**
     * Exchange closed
     */
    EXCHANGE_CLOSED(2, "Exchange closed"),

    /**
     * Other
     */
    OTHER(99, "Other"),

    /**
     * Invalid execution trader
     */
    INVALID_EXECUTION_TRADER(1005, "Invalid execution trader"),

    /**
     * Invalid decision maker
     */
    INVALID_DECISION_MAKER(1006, "Invalid decision maker"),

    /**
     * Invalid client
     */
    INVALID_CLIENT_ID(1007, "Invalid client"),

    /**
     * Invalid Party Role Qualifier for Client Id Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID(1008, "Invalid Party Role Qualifier for Client Id Party group"),

    /**
     * Invalid Party Role Qualifier for Executing Trader Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER(1009, "Invalid Party Role Qualifier for Executing Trader Party group"),

    /**
     * Invalid Party Role Qualifier for Investment Decision Maker Party group
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER(1010, "Invalid Party Role Qualifier for Investment Decision Maker Party group"),

    /**
     * Missing OrderOrigination for sponsored access connection
     */
    MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION(1055, "Missing OrderOrigination for sponsored access connection"),

    /**
     * Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended
     */
    OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION(1061, "Entry/modification/cancellation of orders and quotes is not possible when an instrument is suspended"),

    /**
     * Invalid PartyID (448) for Client ID
     */
    INVALID_PARTY_ID_FOR_CLIENT_ID(1070, "Invalid PartyID (448) for Client ID"),

    /**
     * Invalid PartyID (448) for Executing Trader
     */
    INVALID_PARTY_ID_FOR_EXECUTING_TRADER(1071, "Invalid PartyID (448) for Executing Trader"),

    /**
     * Invalid PartyID (448) for Investment Decision Maker
     */
    INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER(1072, "Invalid PartyID (448) for Investment Decision Maker"),

    /**
     * Invalid PartyRoleQualifier (2376) for PartyID (448)
     */
    INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID(1075, "Invalid PartyRoleQualifier (2376) for PartyID (448)"),

    /**
     * Missing ClearingMemberCode
     */
    MISSING_CLEARING_MEMBER_CODE(1076, "Missing ClearingMemberCode"),

    /**
     * Forbidden ClearingMemberCode
     */
    FORBIDDEN_CLEARING_MEMBER_CODE(1077, "Forbidden ClearingMemberCode"),

    /**
     * Invalid Client ID for sponsored connection
     */
    INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION(1078, "Invalid Client ID for sponsored connection"),

    /**
     * Forbidden OrderCapacity value for sponsored connection
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION(1080, "Forbidden OrderCapacity value for sponsored connection"),

    /**
     * Market Model not supported sponsored connection
     */
    MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION(1081, "Market Model not supported sponsored connection"),

    /**
     * Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI
     */
    INVALID_CLEARING_MEMBER_CODE_LENGTH(1085, "Clearing Member code must be 4-digit number in case of custom codes and 20-char string in case of LEI"),

    /**
     * Multiple quotes for the same instrument within Mass Quote message
     */
    DUPLICATE_INSTRUMENT(1202, "Multiple quotes for the same instrument within Mass Quote message"),

    /**
     * Invalid quotes count value
     */
    INVALID_QUOTES_COUNT(1204, "Invalid quotes count value"),

    /**
     * Forbidden OrderCapacity (528) value for Mass Quote
     */
    FORBIDDEN_ORDER_CAPACITY_VALUE(1210, "Forbidden OrderCapacity (528) value for Mass Quote"),

    /**
     * LiquidityProvisionActivity flag (within mifidFields.flags) in binary Mass Quote meesage must be always set to 1
     */
    LIQUIDITY_PROVISION_ACTIVITY_FLAG_NOT_SET_FOR_MASS_QUOTE(1212, "LiquidityProvisionActivity flag (within mifidFields.flags) in binary Mass Quote meesage must be always set to 1");

    private final int wire;

    private final String description;

    MassQuoteRejectionReason(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MassQuoteRejectionReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 2 -> Optional.of(EXCHANGE_CLOSED);
            case 99 -> Optional.of(OTHER);
            case 1005 -> Optional.of(INVALID_EXECUTION_TRADER);
            case 1006 -> Optional.of(INVALID_DECISION_MAKER);
            case 1007 -> Optional.of(INVALID_CLIENT_ID);
            case 1008 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_CLIENT_ID);
            case 1009 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_EXECUTING_TRADER);
            case 1010 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_INVESTMENT_DECISION_MAKER);
            case 1055 -> Optional.of(MISSING_ORDER_ORIGINATION_FOR_SPONSORED_ACCESS_CONNECTION);
            case 1061 -> Optional.of(OPERATIONS_ON_ORDERS_AND_QUOTES_FORBIDDEN_DURING_INSTRUMENT_SUSPENSION);
            case 1070 -> Optional.of(INVALID_PARTY_ID_FOR_CLIENT_ID);
            case 1071 -> Optional.of(INVALID_PARTY_ID_FOR_EXECUTING_TRADER);
            case 1072 -> Optional.of(INVALID_PARTY_ID_FOR_INVESTMENT_DECISION_MAKER);
            case 1075 -> Optional.of(INVALID_PARTY_ROLE_QUALIFIER_FOR_PARTY_ID);
            case 1076 -> Optional.of(MISSING_CLEARING_MEMBER_CODE);
            case 1077 -> Optional.of(FORBIDDEN_CLEARING_MEMBER_CODE);
            case 1078 -> Optional.of(INVALID_CLIENT_ID_FOR_SPONSORED_CONNECTION);
            case 1080 -> Optional.of(FORBIDDEN_ORDER_CAPACITY_VALUE_FOR_SPONSORED_CONNECTION);
            case 1081 -> Optional.of(MARKET_MODEL_NOT_SUPPORTED_ON_SPONSORED_CONNECTION);
            case 1085 -> Optional.of(INVALID_CLEARING_MEMBER_CODE_LENGTH);
            case 1202 -> Optional.of(DUPLICATE_INSTRUMENT);
            case 1204 -> Optional.of(INVALID_QUOTES_COUNT);
            case 1210 -> Optional.of(FORBIDDEN_ORDER_CAPACITY_VALUE);
            case 1212 -> Optional.of(LIQUIDITY_PROVISION_ACTIVITY_FLAG_NOT_SET_FOR_MASS_QUOTE);
            default -> Optional.empty();
        };
    }
}
