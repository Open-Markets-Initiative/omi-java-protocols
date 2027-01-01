package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Asks the gateway router for the member's partition list. Carries the Request Message Header alone, with Partition Id sent as zero
     */
    GR_REQUEST_MESSAGE((short) 2400),

    /**
     * Returns the addresses of every partition the member must connect to, together with the session key and the cryptographic material for those connections
     */
    GR_RESPONSE_MESSAGE((short) 2401),

    /**
     * Declares to an allocated gateway server that the member application is using encryption. Sent unencrypted as the first message on each partition connection, carrying the Request Message Header alone
     */
    GR_SECURE_USER_REGISTRATION_REQUEST_MESSAGE((short) 23008),

    /**
     * Acknowledges the registration. Carries the Message Header alone, whose Error Code terminates the connection when set
     */
    GR_SECURE_USER_REGISTRATION_RESPONSE_MESSAGE((short) 23009),

    /**
     * Keeps the connection alive, sent after thirty seconds of inactivity. The host disconnects the socket after two missed in succession. Carries the Request Message Header alone
     */
    HEARTBEAT_MESSAGE((short) 23506),

    /**
     * Logs the member on to a partition of the drop copy service
     */
    DC_SIGNON_IN_MESSAGE((short) 2500),

    /**
     * Confirms the logon, or terminates the connection when Error Code is set
     */
    DC_SIGNON_OUT_MESSAGE((short) 2501),

    /**
     * Signs the user off the partition
     */
    DC_SIGN_OFF_MESSAGE((short) 2320),

    /**
     * Subscribes to the trade only drop copy on this partition from the named sequence number
     */
    DC_TRD_SUBSCRIPTION_REQUEST_MESSAGE((short) 8000),

    /**
     * Subscribes to the order and trade drop copy on this partition from the named sequence number
     */
    DC_ONT_SUBSCRIPTION_REQUEST_MESSAGE((short) 9000),

    /**
     * Rejects a trade only request, the reason given in the Error Code of the Message Header
     */
    DC_ERROR_RESPONSE_TRADE_MESSAGE((short) 8006),

    /**
     * Rejects an order and trade request, the reason given in the Error Code of the Message Header
     */
    DC_ERROR_RESPONSE_ORDER_MESSAGE((short) 9006),

    /**
     * Confirms a trade
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222),

    /**
     * Confirms the cancellation of a trade
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282),

    /**
     * Rejects a trade cancellation
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286),

    /**
     * Confirms the modification of a trade
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287),

    /**
     * Rejects a trade modification
     */
    TRADE_MODIFY_REJECTED_MESSAGE((short) 2288),

    /**
     * Approves a give up, with 'A' in Giveup Flag
     */
    GIVEUP_APP_CONFIRM_MESSAGE((short) 4506),

    /**
     * Rejects a give up
     */
    GIVEUP_REJ_CONFIRM_MESSAGE((short) 4507),

    /**
     * Confirms the price of an order
     */
    PRICE_CONFIRMATION_MESSAGE((short) 2012),

    /**
     * Rejects an order modification
     */
    ORDER_MOD_REJECT_MESSAGE((short) 2042),

    /**
     * Rejects an order cancellation
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 2072),

    /**
     * Confirms an order
     */
    ORDER_CONFIRMATION_MESSAGE((short) 2073),

    /**
     * Confirms an order modification
     */
    ORDER_MOD_CONFIRMATION_MESSAGE((short) 2074),

    /**
     * Confirms an order cancellation
     */
    ORDER_CANCEL_CONFIRMATION_MESSAGE((short) 2075),

    /**
     * Reports an order frozen and referred to Nse Control
     */
    FREEZE_TO_CONTROL_MESSAGE((short) 2170),

    /**
     * Reports a stop loss order triggered and brought to the market
     */
    ON_STOP_NOTIFICATION_MESSAGE((short) 2212),

    /**
     * Reports an error on an order
     */
    ORDER_ERROR_MESSAGE((short) 2231),

    /**
     * Reports an order cancelled in a batch cancellation
     */
    BATCH_ORDER_CANCEL_MESSAGE((short) 9002),

    /**
     * Confirms a spread order
     */
    SP_ORDER_CONFIRMATION_MESSAGE((short) 2124),

    /**
     * Confirms a two leg order
     */
    TWOL_ORDER_CONFIRMATION_MESSAGE((short) 2125),

    /**
     * Confirms a three leg order
     */
    THRL_ORDER_CONFIRMATION_MESSAGE((short) 2126),

    /**
     * Rejects a spread order cancellation
     */
    SP_ORDER_CXL_REJECTED_MESSAGE((short) 2127),

    /**
     * Confirms a spread order cancellation
     */
    SP_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2130),

    /**
     * Confirms a two leg order cancellation
     */
    TWOL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2131),

    /**
     * Confirms a three leg order cancellation
     */
    THRL_ORDER_CXL_CONFIRMATION_MESSAGE((short) 2132),

    /**
     * Rejects a spread order modification
     */
    SP_ORDER_MOD_REJECT_MESSAGE((short) 2133),

    /**
     * Confirms a spread order modification
     */
    SP_ORDER_MOD_CONFIRMATION_MESSAGE((short) 2136),

    /**
     * Rejects a spread order
     */
    SP_ORDER_REJECTED_MESSAGE((short) 2154),

    /**
     * Reports an error on a two leg order
     */
    TWOL_ORDER_ERROR_MESSAGE((short) 2155),

    /**
     * Reports an error on a three leg order
     */
    THRL_ORDER_ERROR_MESSAGE((short) 2156),

    /**
     * Reports a spread order cancelled in a batch cancellation
     */
    BATCH_SPREAD_CXL_OUT_MESSAGE((short) 9004);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
