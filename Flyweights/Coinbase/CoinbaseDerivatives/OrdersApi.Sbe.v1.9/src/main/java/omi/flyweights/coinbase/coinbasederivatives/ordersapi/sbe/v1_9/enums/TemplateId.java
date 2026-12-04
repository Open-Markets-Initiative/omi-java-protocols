package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums;

/**
 * Template ID used to encode the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * LogonMessage
     */
    SESSION_LOGON_MESSAGE(100),

    /**
     * LogonConfMessage
     */
    SESSION_LOGON_CONF_MESSAGE(200),

    /**
     * LogoutMessage
     */
    SESSION_LOGOUT_MESSAGE(101),

    /**
     * LoggedOutMessage
     */
    SESSION_LOGGED_OUT_MESSAGE(201),

    /**
     * HeartbeatMessage
     */
    SESSION_HEARTBEAT_MESSAGE(10),

    /**
     * TestRequestMessage
     */
    SESSION_TEST_REQUEST_MESSAGE(11),

    /**
     * ResendRequestMessage
     */
    SESSION_RESEND_REQUEST_MESSAGE(102),

    /**
     * GapFillMessage
     */
    SESSION_GAP_FILL_MESSAGE(202),

    /**
     * RejectMessage
     */
    REJECT_MESSAGE(210),

    /**
     * PingMessage
     */
    PING_MESSAGE(102),

    /**
     * PongMessage
     */
    PONG_MESSAGE(202),

    /**
     * InstrumentInfoRequestMessage
     */
    INSTRUMENT_INFO_REQUEST_MESSAGE(103),

    /**
     * InstrumentInfoMessage
     */
    INSTRUMENT_INFO_MESSAGE(203),

    /**
     * SetAccountMessage
     */
    SET_ACCOUNT_MESSAGE(105),

    /**
     * SetTraderMessage
     */
    SET_TRADER_MESSAGE(106),

    /**
     * SetAckMessage
     */
    SET_ACK_MESSAGE(205),

    /**
     * NewOrderMessage
     */
    NEW_ORDER_MESSAGE(110),

    /**
     * NewIocOrderMessage
     */
    NEW_IOC_ORDER_MESSAGE(111),

    /**
     * OrderEnteredMessage
     */
    ORDER_ENTERED_MESSAGE(210),

    /**
     * ReplaceOrderMessage
     */
    REPLACE_ORDER_MESSAGE(120),

    /**
     * ObsoleteStreamOrderMessage
     */
    OBSOLETE_STREAM_ORDER_MESSAGE(121),

    /**
     * OrderRejectMessage
     */
    ORDER_REJECT_MESSAGE(221),

    /**
     * OrderReplacedMessage
     */
    ORDER_REPLACED_MESSAGE(220),

    /**
     * CancelOrderMessage
     */
    CANCEL_ORDER_MESSAGE(130),

    /**
     * OrderCanceledMessage
     */
    ORDER_CANCELED_MESSAGE(230),

    /**
     * CancelOrderRejectMessage
     */
    CANCEL_ORDER_REJECT_MESSAGE(233),

    /**
     * MassCancelOrderMessage
     */
    MASS_CANCEL_ORDER_MESSAGE(131),

    /**
     * MassCancelOrderAckMessage
     */
    MASS_CANCEL_ORDER_ACK_MESSAGE(231),

    /**
     * MassCancelOrderRejectMessage
     */
    MASS_CANCEL_ORDER_REJECT_MESSAGE(232),

    /**
     * UnlockTradingMessage
     */
    UNLOCK_TRADING_MESSAGE(132),

    /**
     * UnlockTradingAckMessage
     */
    UNLOCK_TRADING_ACK_MESSAGE(234),

    /**
     * UnlockTradingRejectMessage
     */
    UNLOCK_TRADING_REJECT_MESSAGE(235),

    /**
     * OrderFilledMessage
     */
    ORDER_FILLED_MESSAGE(240),

    /**
     * SpreadOrderFilledMessage
     */
    SPREAD_ORDER_FILLED_MESSAGE(241),

    /**
     * LastExecIdRequestMessage
     */
    LAST_EXEC_ID_REQUEST_MESSAGE(150),

    /**
     * LastExecIdMessage
     */
    LAST_EXEC_ID_MESSAGE(250),

    /**
     * EventResendRequestMessage
     */
    EVENT_RESEND_REQUEST_MESSAGE(152),

    /**
     * EventResendCompleteMessage
     */
    EVENT_RESEND_COMPLETE_MESSAGE(252),

    /**
     * EventResendRejectMessage
     */
    EVENT_RESEND_REJECT_MESSAGE(253),

    /**
     * ResetOptionsFillProtectionMessage
     */
    RESET_OPTIONS_FILL_PROTECTION_MESSAGE(160),

    /**
     * ResetOptionsFillProtectionAckMessage
     */
    RESET_OPTIONS_FILL_PROTECTION_ACK_MESSAGE(260),

    /**
     * ResetOptionsFillProtectionRejectMessage
     */
    RESET_OPTIONS_FILL_PROTECTION_REJECT_MESSAGE(261);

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
