package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Type of the message, for example Login
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The login message authenticates a user establishing a connection to the trading port service. The login message must be the first message sent by the client application to request the initiation of a trading port session
     */
    LOGIN(2),

    /**
     * The login response message. The result field describes the login status, indicating whether the login was successful or not (i.e. successful login)
     */
    LOGIN_RESPONSE(3),

    /**
     * The logout message is sent from the client application to terminate the communication session with the trading port
     */
    LOGOUT(11),

    /**
     * The logout response message confirms the client logout message
     */
    LOGOUT_RESPONSE(14),

    /**
     * The ConnectionClose message confirms the termination of a session through the trading port service
     */
    CONNECTION_CLOSE(12),

    /**
     * Heartbeat message
     */
    HEARTBEAT(13),

    /**
     * The reject message is sent by the trading port service when receiving an erroneous message that cannot be further processed
     */
    REJECT(15),

    /**
     * Create a SeqNum gap bettwen current SeqNum and header::seqNum
     */
    GAP_FILL(34),

    /**
     * The internal message for a test purpose
     */
    TEST(1),

    /**
     * Test event
     */
    TEST_EVENT(255),

    /**
     * The Trading Session Status provides information on the status of a trading session
     */
    TRADING_SESSION_STATUS(35),

    /**
     * Message used to add new orders to the system
     */
    ORDER_ADD(4),

    /**
     * The message is a response to an OrderAdd message and includes the order execution status
     */
    ORDER_ADD_RESPONSE(5),

    /**
     * Message used to cancel the previously submitted order
     */
    ORDER_CANCEL(6),

    /**
     * The message is a response to an order cancel request and contains information about its execution, in particular whether the order to cancel was found or not
     */
    ORDER_CANCEL_RESPONSE(7),

    /**
     * Message used to modify the submitted order
     */
    ORDER_MODIFY(8),

    /**
     * The response message for an OrderModify
     */
    ORDER_MODIFY_RESPONSE(9),

    /**
     * Message used to cancel multiple existing orders
     */
    ORDER_MASS_CANCEL(29),

    /**
     * Response to message used to cancel multiple existing orders
     */
    ORDER_MASS_CANCEL_RESPONSE(30),

    /**
     * The message used to report trades between counterparties (i.e. generated when two or more orders are matched)
     */
    ORDER_EXECUTE(10),

    /**
     * Mass Quote
     */
    MASS_QUOTE(24),

    /**
     * The response to a MassQuote message
     */
    MASS_QUOTE_RESPONSE(25),

    /**
     * Market Maker command request
     */
    MARKET_MAKER_COMMAND(32),

    /**
     * The response to the Market Maker command
     */
    MARKET_MAKER_COMMAND_RESPONSE(33),

    /**
     * The information for the MM that one of the quotes has been crossed
     */
    REQUEST_FOR_EXECUTION(28),

    /**
     * Message send during the IPO to the sell side or during the Tender Offer to the buy side
     */
    BID_OFFER_UPDATE(31),

    /**
     * Trade Capture Report - single side
     */
    TRADE_CAPTURE_REPORT_SINGLE(18),

    /**
     * Trade Capture Report - dual sided
     */
    TRADE_CAPTURE_REPORT_DUAL(19),

    /**
     * The message is a response to an Trade Capture Report message, containing the state of TCR execution
     */
    TRADE_CAPTURE_REPORT_RESPONSE(20),

    /**
     * Message used to inform about cancellation of previously accepted Trade
     */
    TRADE_BUST(23);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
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
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
