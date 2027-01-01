package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * Identifier of the message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * LogonMessage
     */
    LOGON_MESSAGE(1),

    /**
     * LogonConfMessage
     */
    LOGON_CONF_MESSAGE(2),

    /**
     * LogoutMessage
     */
    LOGOUT_MESSAGE(4),

    /**
     * LoggedOutMessage
     */
    LOGGED_OUT_MESSAGE(5),

    /**
     * HeartbeatMessage
     */
    HEARTBEAT_MESSAGE(10),

    /**
     * TestRequestMessage
     */
    TEST_REQUEST_MESSAGE(11),

    /**
     * ResendRequestMessage
     */
    RESEND_REQUEST_MESSAGE(20),

    /**
     * GapFillMessage
     */
    GAP_FILL_MESSAGE(21),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(30),

    /**
     * NewOrderRequestMessage
     */
    NEW_ORDER_REQUEST_MESSAGE(100),

    /**
     * AmendOrderRequestMessage
     */
    AMEND_ORDER_REQUEST_MESSAGE(110),

    /**
     * CancelOrderRequestMessage
     */
    CANCEL_ORDER_REQUEST_MESSAGE(120),

    /**
     * CancelOrderByIdRequestMessage
     */
    CANCEL_ORDER_BY_ID_REQUEST_MESSAGE(125),

    /**
     * MassQuoteRequestMessage
     */
    MASS_QUOTE_REQUEST_MESSAGE(130),

    /**
     * MassCancelRequestMessage
     */
    MASS_CANCEL_REQUEST_MESSAGE(140),

    /**
     * MassQuoteCancelRequestMessage
     */
    MASS_QUOTE_CANCEL_REQUEST_MESSAGE(145),

    /**
     * GetMassQuoteMmpStatusRequestMessage
     */
    GET_MASS_QUOTE_MMP_STATUS_REQUEST_MESSAGE(155),

    /**
     * GetOrdersMmpStatusRequestMessage
     */
    GET_ORDERS_MMP_STATUS_REQUEST_MESSAGE(156),

    /**
     * NewOrderResponseMessage
     */
    NEW_ORDER_RESPONSE_MESSAGE(200),

    /**
     * NewOrderRejectMessage
     */
    NEW_ORDER_REJECT_MESSAGE(202),

    /**
     * AmendOrderResponseMessage
     */
    AMEND_ORDER_RESPONSE_MESSAGE(210),

    /**
     * AmendOrderRejectMessage
     */
    AMEND_ORDER_REJECT_MESSAGE(212),

    /**
     * CancelOrderResponseMessage
     */
    CANCEL_ORDER_RESPONSE_MESSAGE(220),

    /**
     * CancelOrderRejectMessage
     */
    CANCEL_ORDER_REJECT_MESSAGE(222),

    /**
     * MassQuoteResponseMessage
     */
    MASS_QUOTE_RESPONSE_MESSAGE(230),

    /**
     * MassQuoteRejectMessage
     */
    MASS_QUOTE_REJECT_MESSAGE(232),

    /**
     * MassCancelResponseMessage
     */
    MASS_CANCEL_RESPONSE_MESSAGE(240),

    /**
     * MassCancelRejectMessage
     */
    MASS_CANCEL_REJECT_MESSAGE(242),

    /**
     * GetMassQuoteMmpStatusResponseMessage
     */
    GET_MASS_QUOTE_MMP_STATUS_RESPONSE_MESSAGE(280),

    /**
     * GetMassQuoteMmpStatusRejectMessage
     */
    GET_MASS_QUOTE_MMP_STATUS_REJECT_MESSAGE(281),

    /**
     * GetOrdersMmpStatusResponseMessage
     */
    GET_ORDERS_MMP_STATUS_RESPONSE_MESSAGE(282),

    /**
     * GetOrdersMmpStatusRejectMessage
     */
    GET_ORDERS_MMP_STATUS_REJECT_MESSAGE(283),

    /**
     * OrderFilledMessage
     */
    ORDER_FILLED_MESSAGE(300),

    /**
     * OrdersCanceledMessage
     */
    ORDERS_CANCELED_MESSAGE(310),

    /**
     * OrderPlacedMessage
     */
    ORDER_PLACED_MESSAGE(312),

    /**
     * MassQuoteOrdersPlacedMessage
     */
    MASS_QUOTE_ORDERS_PLACED_MESSAGE(314),

    /**
     * OrderFillsContinuedMessage
     */
    ORDER_FILLS_CONTINUED_MESSAGE(316),

    /**
     * MassQuoteFillsContinuedMessage
     */
    MASS_QUOTE_FILLS_CONTINUED_MESSAGE(318),

    /**
     * MassQuoteMmpTriggeredMessage
     */
    MASS_QUOTE_MMP_TRIGGERED_MESSAGE(320),

    /**
     * OrdersMmpTriggeredMessage
     */
    ORDERS_MMP_TRIGGERED_MESSAGE(322),

    /**
     * MassQuoteMmpUnfrozenMessage
     */
    MASS_QUOTE_MMP_UNFROZEN_MESSAGE(324),

    /**
     * OrdersMmpUnfrozenMessage
     */
    ORDERS_MMP_UNFROZEN_MESSAGE(326),

    /**
     * PositionMovedMessage
     */
    POSITION_MOVED_MESSAGE(330);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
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
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
