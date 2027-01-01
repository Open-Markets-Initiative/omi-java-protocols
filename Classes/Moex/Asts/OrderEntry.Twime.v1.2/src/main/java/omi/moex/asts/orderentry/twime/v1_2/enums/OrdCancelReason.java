package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * OrdCancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdCancelReason {

    /**
     * OrdCancelReason
     */
    NO_VALUE((short) 255, "OrdCancelReason"),

    /**
     * By trading rules
     */
    BY_TRADING_RULES((short) 0, "By trading rules"),

    /**
     * Price move limit breached
     */
    PRICE_MOVE_LIMIT_BREACHED((short) 1, "Price move limit breached"),

    /**
     * Iceberg order
     */
    ICEBERG_ORDER((short) 2, "Iceberg order"),

    /**
     * Market order
     */
    MARKET_ORDER((short) 3, "Market order"),

    /**
     * Market order with price
     */
    MARKET_ORDER_WITH_PRICE((short) 4, "Market order with price"),

    /**
     * Canceled by operator
     */
    CANCELED_BY_OPERATOR((short) 5, "Canceled by operator"),

    /**
     * Closing auction price conditions
     */
    CLOSING_AUCTION_PRICE_CONDITIONS((short) 6, "Closing auction price conditions"),

    /**
     * Canceled due to depo account suspention
     */
    CANCELED_DUE_TO_DEPO_ACCOUNT_SUSPENTION((short) 7, "Canceled due to depo account suspention"),

    /**
     * Cancellation of unconfirmed negotiated orders
     */
    CANCELLATION_OF_UNCONFIRMED_NEGOTIATED_ORDERS((short) 8, "Cancellation of unconfirmed negotiated orders"),

    /**
     * Cancellation of unconfirmed transfers
     */
    CANCELLATION_OF_UNCONFIRMED_TRANSFERS((short) 9, "Cancellation of unconfirmed transfers"),

    /**
     * Cancellation of orders from external systems
     */
    CANCELLATION_OF_ORDERS_FROM_EXTERNAL_SYSTEMS((short) 10, "Cancellation of orders from external systems"),

    /**
     * Cancellation of orders awaiting activation event
     */
    CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_EVENT((short) 11, "Cancellation of orders awaiting activation event"),

    /**
     * Cancellation of orders awaiting activation time
     */
    CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_TIME((short) 12, "Cancellation of orders awaiting activation time"),

    /**
     * Canceled during the market suspension sequence
     */
    CANCELED_DURING_THE_MARKET_SUSPENSION_SEQUENCE((short) 13, "Canceled during the market suspension sequence"),

    /**
     * Canceled during the board suspension sequence
     */
    CANCELED_DURING_THE_BOARD_SUSPENSION_SEQUENCE((short) 14, "Canceled during the board suspension sequence"),

    /**
     * Canceled during the board trading mode change
     */
    CANCELED_DURING_THE_BOARD_TRADING_MODE_CHANGE((short) 15, "Canceled during the board trading mode change"),

    /**
     * Canceled during the security suspension sequence
     */
    CANCELED_DURING_THE_SECURITY_SUSPENSION_SEQUENCE((short) 16, "Canceled during the security suspension sequence"),

    /**
     * Canceled during the security trading mode change
     */
    CANCELED_DURING_THE_SECURITY_TRADING_MODE_CHANGE((short) 17, "Canceled during the security trading mode change"),

    /**
     * Canceled during the default management
     */
    CANCELED_DURING_THE_DEFAULT_MANAGEMENT((short) 18, "Canceled during the default management"),

    /**
     * Canceled to start early settlement
     */
    CANCELED_TO_START_EARLY_SETTLEMENT((short) 19, "Canceled to start early settlement"),

    /**
     * Trading closed for bankacc
     */
    TRADING_CLOSED_FOR_BANKACC((short) 20, "Trading closed for bankacc"),

    /**
     * Canceled on single limit check
     */
    CANCELED_ON_SINGLE_LIMIT_CHECK((short) 21, "Canceled on single limit check"),

    /**
     * Cancel orders time event
     */
    CANCEL_ORDERS_TIME_EVENT((short) 22, "Cancel orders time event"),

    /**
     * Cross trade check
     */
    CROSS_TRADE_CHECK((short) 23, "Cross trade check"),

    /**
     * Market maker trade check
     */
    MARKET_MAKER_TRADE_CHECK((short) 24, "Market maker trade check"),

    /**
     * Not enough collateral (on activation)
     */
    NOT_ENOUGH_COLLATERAL_ON_ACTIVATION((short) 25, "Not enough collateral (on activation)"),

    /**
     * Canceled during the firm suspension sequence
     */
    CANCELED_DURING_THE_FIRM_SUSPENSION_SEQUENCE((short) 26, "Canceled during the firm suspension sequence"),

    /**
     * Canceled during the user suspension sequence
     */
    CANCELED_DURING_THE_USER_SUSPENSION_SEQUENCE((short) 27, "Canceled during the user suspension sequence"),

    /**
     * Canceled during the trading account suspension sequence
     */
    CANCELED_DURING_THE_TRADING_ACCOUNT_SUSPENSION_SEQUENCE((short) 28, "Canceled during the trading account suspension sequence"),

    /**
     * Canceled during the instrument group suspension sequence
     */
    CANCELED_DURING_THE_INSTRUMENT_GROUP_SUSPENSION_SEQUENCE((short) 29, "Canceled during the instrument group suspension sequence"),

    /**
     * Value of the market order is less then one lot
     */
    VALUE_OF_THE_MARKET_ORDER_IS_LESS_THEN_ONE_LOT((short) 30, "Value of the market order is less then one lot"),

    /**
     * Canceled during the user's trading suspension sequence
     */
    CANCELED_DURING_THE_USERS_TRADING_SUSPENSION_SEQUENCE((short) 31, "Canceled during the user's trading suspension sequence"),

    /**
     * Canceled due to the prohibited period order
     */
    CANCELED_DUE_TO_THE_PROHIBITED_PERIOD_ORDER((short) 32, "Canceled due to the prohibited period order"),

    /**
     * Canceled during the client code suspension sequence
     */
    CANCELED_DURING_THE_CLIENT_CODE_SUSPENSION_SEQUENCE((short) 33, "Canceled during the client code suspension sequence"),

    /**
     * Cancellation of a passive order during cross trade check
     */
    CANCELLATION_OF_A_PASSIVE_ORDER_DURING_CROSS_TRADE_CHECK((short) 34, "Cancellation of a passive order during cross trade check"),

    /**
     * Market order depth limit breached
     */
    MARKET_ORDER_DEPTH_LIMIT_BREACHED((short) 35, "Market order depth limit breached"),

    /**
     * Cancellation of active quotes due to the trading session end
     */
    CANCELLATION_OF_ACTIVE_QUOTES_DUE_TO_THE_TRADING_SESSION_END((short) 36, "Cancellation of active quotes due to the trading session end"),

    /**
     * Internal liquidity order is rejected before trade conclusion with external quote
     */
    INTERNAL_LIQUIDITY_ORDER_IS_REJECTED_BEFORE_TRADE_CONCLUSION_WITH_EXTERNAL_QUOTE((short) 37, "Internal liquidity order is rejected before trade conclusion with external quote"),

    /**
     * Quote is rejected before matching with active order
     */
    QUOTE_IS_REJECTED_BEFORE_MATCHING_WITH_ACTIVE_ORDER((short) 38, "Quote is rejected before matching with active order"),

    /**
     * Canceled due to liquidity provider confirmation timeout
     */
    CANCELED_DUE_TO_LIQUIDITY_PROVIDER_CONFIRMATION_TIMEOUT((short) 39, "Canceled due to liquidity provider confirmation timeout"),

    /**
     * Declined by liquidity provider
     */
    DECLINED_BY_LIQUIDITY_PROVIDER((short) 40, "Declined by liquidity provider"),

    /**
     * Canceled due to collateral deficiency for external quote of liquidity provider
     */
    CANCELED_DUE_TO_COLLATERAL_DEFICIENCY_FOR_EXTERNAL_QUOTE_OF_LIQUIDITY_PROVIDER((short) 41, "Canceled due to collateral deficiency for external quote of liquidity provider");

    private final short wire;

    private final String description;

    OrdCancelReason(short wire, String description) {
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
    public static Optional<OrdCancelReason> fromWire(short wire) {
        return switch (wire) {
            case 255 -> Optional.of(NO_VALUE);
            case 0 -> Optional.of(BY_TRADING_RULES);
            case 1 -> Optional.of(PRICE_MOVE_LIMIT_BREACHED);
            case 2 -> Optional.of(ICEBERG_ORDER);
            case 3 -> Optional.of(MARKET_ORDER);
            case 4 -> Optional.of(MARKET_ORDER_WITH_PRICE);
            case 5 -> Optional.of(CANCELED_BY_OPERATOR);
            case 6 -> Optional.of(CLOSING_AUCTION_PRICE_CONDITIONS);
            case 7 -> Optional.of(CANCELED_DUE_TO_DEPO_ACCOUNT_SUSPENTION);
            case 8 -> Optional.of(CANCELLATION_OF_UNCONFIRMED_NEGOTIATED_ORDERS);
            case 9 -> Optional.of(CANCELLATION_OF_UNCONFIRMED_TRANSFERS);
            case 10 -> Optional.of(CANCELLATION_OF_ORDERS_FROM_EXTERNAL_SYSTEMS);
            case 11 -> Optional.of(CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_EVENT);
            case 12 -> Optional.of(CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_TIME);
            case 13 -> Optional.of(CANCELED_DURING_THE_MARKET_SUSPENSION_SEQUENCE);
            case 14 -> Optional.of(CANCELED_DURING_THE_BOARD_SUSPENSION_SEQUENCE);
            case 15 -> Optional.of(CANCELED_DURING_THE_BOARD_TRADING_MODE_CHANGE);
            case 16 -> Optional.of(CANCELED_DURING_THE_SECURITY_SUSPENSION_SEQUENCE);
            case 17 -> Optional.of(CANCELED_DURING_THE_SECURITY_TRADING_MODE_CHANGE);
            case 18 -> Optional.of(CANCELED_DURING_THE_DEFAULT_MANAGEMENT);
            case 19 -> Optional.of(CANCELED_TO_START_EARLY_SETTLEMENT);
            case 20 -> Optional.of(TRADING_CLOSED_FOR_BANKACC);
            case 21 -> Optional.of(CANCELED_ON_SINGLE_LIMIT_CHECK);
            case 22 -> Optional.of(CANCEL_ORDERS_TIME_EVENT);
            case 23 -> Optional.of(CROSS_TRADE_CHECK);
            case 24 -> Optional.of(MARKET_MAKER_TRADE_CHECK);
            case 25 -> Optional.of(NOT_ENOUGH_COLLATERAL_ON_ACTIVATION);
            case 26 -> Optional.of(CANCELED_DURING_THE_FIRM_SUSPENSION_SEQUENCE);
            case 27 -> Optional.of(CANCELED_DURING_THE_USER_SUSPENSION_SEQUENCE);
            case 28 -> Optional.of(CANCELED_DURING_THE_TRADING_ACCOUNT_SUSPENSION_SEQUENCE);
            case 29 -> Optional.of(CANCELED_DURING_THE_INSTRUMENT_GROUP_SUSPENSION_SEQUENCE);
            case 30 -> Optional.of(VALUE_OF_THE_MARKET_ORDER_IS_LESS_THEN_ONE_LOT);
            case 31 -> Optional.of(CANCELED_DURING_THE_USERS_TRADING_SUSPENSION_SEQUENCE);
            case 32 -> Optional.of(CANCELED_DUE_TO_THE_PROHIBITED_PERIOD_ORDER);
            case 33 -> Optional.of(CANCELED_DURING_THE_CLIENT_CODE_SUSPENSION_SEQUENCE);
            case 34 -> Optional.of(CANCELLATION_OF_A_PASSIVE_ORDER_DURING_CROSS_TRADE_CHECK);
            case 35 -> Optional.of(MARKET_ORDER_DEPTH_LIMIT_BREACHED);
            case 36 -> Optional.of(CANCELLATION_OF_ACTIVE_QUOTES_DUE_TO_THE_TRADING_SESSION_END);
            case 37 -> Optional.of(INTERNAL_LIQUIDITY_ORDER_IS_REJECTED_BEFORE_TRADE_CONCLUSION_WITH_EXTERNAL_QUOTE);
            case 38 -> Optional.of(QUOTE_IS_REJECTED_BEFORE_MATCHING_WITH_ACTIVE_ORDER);
            case 39 -> Optional.of(CANCELED_DUE_TO_LIQUIDITY_PROVIDER_CONFIRMATION_TIMEOUT);
            case 40 -> Optional.of(DECLINED_BY_LIQUIDITY_PROVIDER);
            case 41 -> Optional.of(CANCELED_DUE_TO_COLLATERAL_DEFICIENCY_FOR_EXTERNAL_QUOTE_OF_LIQUIDITY_PROVIDER);
            default -> Optional.empty();
        };
    }
}
