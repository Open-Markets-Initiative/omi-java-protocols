package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * OrdCancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdCancelReason {

    /**
     * OrdCancelReason
     */
    NO_VALUE((short) 255),

    /**
     * By trading rules
     */
    BY_TRADING_RULES((short) 0),

    /**
     * Price move limit breached
     */
    PRICE_MOVE_LIMIT_BREACHED((short) 1),

    /**
     * Iceberg order
     */
    ICEBERG_ORDER((short) 2),

    /**
     * Market order
     */
    MARKET_ORDER((short) 3),

    /**
     * Market order with price
     */
    MARKET_ORDER_WITH_PRICE((short) 4),

    /**
     * Canceled by operator
     */
    CANCELED_BY_OPERATOR((short) 5),

    /**
     * Closing auction price conditions
     */
    CLOSING_AUCTION_PRICE_CONDITIONS((short) 6),

    /**
     * Canceled due to depo account suspention
     */
    CANCELED_DUE_TO_DEPO_ACCOUNT_SUSPENTION((short) 7),

    /**
     * Cancellation of unconfirmed negotiated orders
     */
    CANCELLATION_OF_UNCONFIRMED_NEGOTIATED_ORDERS((short) 8),

    /**
     * Cancellation of unconfirmed transfers
     */
    CANCELLATION_OF_UNCONFIRMED_TRANSFERS((short) 9),

    /**
     * Cancellation of orders from external systems
     */
    CANCELLATION_OF_ORDERS_FROM_EXTERNAL_SYSTEMS((short) 10),

    /**
     * Cancellation of orders awaiting activation event
     */
    CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_EVENT((short) 11),

    /**
     * Cancellation of orders awaiting activation time
     */
    CANCELLATION_OF_ORDERS_AWAITING_ACTIVATION_TIME((short) 12),

    /**
     * Canceled during the market suspension sequence
     */
    CANCELED_DURING_THE_MARKET_SUSPENSION_SEQUENCE((short) 13),

    /**
     * Canceled during the board suspension sequence
     */
    CANCELED_DURING_THE_BOARD_SUSPENSION_SEQUENCE((short) 14),

    /**
     * Canceled during the board trading mode change
     */
    CANCELED_DURING_THE_BOARD_TRADING_MODE_CHANGE((short) 15),

    /**
     * Canceled during the security suspension sequence
     */
    CANCELED_DURING_THE_SECURITY_SUSPENSION_SEQUENCE((short) 16),

    /**
     * Canceled during the security trading mode change
     */
    CANCELED_DURING_THE_SECURITY_TRADING_MODE_CHANGE((short) 17),

    /**
     * Canceled during the default management
     */
    CANCELED_DURING_THE_DEFAULT_MANAGEMENT((short) 18),

    /**
     * Canceled to start early settlement
     */
    CANCELED_TO_START_EARLY_SETTLEMENT((short) 19),

    /**
     * Trading closed for bankacc
     */
    TRADING_CLOSED_FOR_BANKACC((short) 20),

    /**
     * Canceled on single limit check
     */
    CANCELED_ON_SINGLE_LIMIT_CHECK((short) 21),

    /**
     * Cancel orders time event
     */
    CANCEL_ORDERS_TIME_EVENT((short) 22),

    /**
     * Cross trade check
     */
    CROSS_TRADE_CHECK((short) 23),

    /**
     * Market maker trade check
     */
    MARKET_MAKER_TRADE_CHECK((short) 24),

    /**
     * Not enough collateral (on activation)
     */
    NOT_ENOUGH_COLLATERAL_ON_ACTIVATION((short) 25),

    /**
     * Canceled during the firm suspension sequence
     */
    CANCELED_DURING_THE_FIRM_SUSPENSION_SEQUENCE((short) 26),

    /**
     * Canceled during the user suspension sequence
     */
    CANCELED_DURING_THE_USER_SUSPENSION_SEQUENCE((short) 27),

    /**
     * Canceled during the trading account suspension sequence
     */
    CANCELED_DURING_THE_TRADING_ACCOUNT_SUSPENSION_SEQUENCE((short) 28),

    /**
     * Canceled during the instrument group suspension sequence
     */
    CANCELED_DURING_THE_INSTRUMENT_GROUP_SUSPENSION_SEQUENCE((short) 29),

    /**
     * Value of the market order is less then one lot
     */
    VALUE_OF_THE_MARKET_ORDER_IS_LESS_THEN_ONE_LOT((short) 30),

    /**
     * Canceled during the user's trading suspension sequence
     */
    CANCELED_DURING_THE_USERS_TRADING_SUSPENSION_SEQUENCE((short) 31),

    /**
     * Canceled due to the prohibited period order
     */
    CANCELED_DUE_TO_THE_PROHIBITED_PERIOD_ORDER((short) 32),

    /**
     * Canceled during the client code suspension sequence
     */
    CANCELED_DURING_THE_CLIENT_CODE_SUSPENSION_SEQUENCE((short) 33),

    /**
     * Cancellation of a passive order during cross trade check
     */
    CANCELLATION_OF_A_PASSIVE_ORDER_DURING_CROSS_TRADE_CHECK((short) 34),

    /**
     * Market order depth limit breached
     */
    MARKET_ORDER_DEPTH_LIMIT_BREACHED((short) 35),

    /**
     * Cancellation of active quotes due to the trading session end
     */
    CANCELLATION_OF_ACTIVE_QUOTES_DUE_TO_THE_TRADING_SESSION_END((short) 36),

    /**
     * Internal liquidity order is rejected before trade conclusion with external quote
     */
    INTERNAL_LIQUIDITY_ORDER_IS_REJECTED_BEFORE_TRADE_CONCLUSION_WITH_EXTERNAL_QUOTE((short) 37),

    /**
     * Quote is rejected before matching with active order
     */
    QUOTE_IS_REJECTED_BEFORE_MATCHING_WITH_ACTIVE_ORDER((short) 38),

    /**
     * Canceled due to liquidity provider confirmation timeout
     */
    CANCELED_DUE_TO_LIQUIDITY_PROVIDER_CONFIRMATION_TIMEOUT((short) 39),

    /**
     * Declined by liquidity provider
     */
    DECLINED_BY_LIQUIDITY_PROVIDER((short) 40),

    /**
     * Canceled due to collateral deficiency for external quote of liquidity provider
     */
    CANCELED_DUE_TO_COLLATERAL_DEFICIENCY_FOR_EXTERNAL_QUOTE_OF_LIQUIDITY_PROVIDER((short) 41);

    private static final OrdCancelReason[] BY_WIRE = new OrdCancelReason[256];

    static {
        for (OrdCancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdCancelReason(short wire) {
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
    public static OrdCancelReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
