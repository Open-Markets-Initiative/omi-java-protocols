package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of the message, for example Login
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The login message authenticates a user establishing a connection to the trading port service. The login message must be the first message sent by the client application to request the initiation of a trading port session
     */
    LOGIN(2, "The login message authenticates a user establishing a connection to the trading port service. The login message must be the first message sent by the client application to request the initiation of a trading port session"),

    /**
     * The login response message. The result field describes the login status, indicating whether the login was successful or not (i.e. successful login)
     */
    LOGIN_RESPONSE(3, "The login response message. The result field describes the login status, indicating whether the login was successful or not (i.e. successful login)"),

    /**
     * The logout message is sent from the client application to terminate the communication session with the trading port
     */
    LOGOUT(11, "The logout message is sent from the client application to terminate the communication session with the trading port"),

    /**
     * The logout response message confirms the client logout message
     */
    LOGOUT_RESPONSE(14, "The logout response message confirms the client logout message"),

    /**
     * The ConnectionClose message confirms the termination of a session through the trading port service
     */
    CONNECTION_CLOSE(12, "The ConnectionClose message confirms the termination of a session through the trading port service"),

    /**
     * Heartbeat message
     */
    HEARTBEAT(13, "Heartbeat message"),

    /**
     * The reject message is sent by the trading port service when receiving an erroneous message that cannot be further processed
     */
    REJECT(15, "The reject message is sent by the trading port service when receiving an erroneous message that cannot be further processed"),

    /**
     * Create a SeqNum gap bettwen current SeqNum and header::seqNum
     */
    GAP_FILL(34, "Create a SeqNum gap bettwen current SeqNum and header::seqNum"),

    /**
     * The internal message for a test purpose
     */
    TEST(1, "The internal message for a test purpose"),

    /**
     * Test event
     */
    TEST_EVENT(255, "Test event"),

    /**
     * The Trading Session Status provides information on the status of a trading session
     */
    TRADING_SESSION_STATUS(35, "The Trading Session Status provides information on the status of a trading session"),

    /**
     * Message used to add new orders to the system
     */
    ORDER_ADD(4, "Message used to add new orders to the system"),

    /**
     * The message is a response to an OrderAdd message and includes the order execution status
     */
    ORDER_ADD_RESPONSE(5, "The message is a response to an OrderAdd message and includes the order execution status"),

    /**
     * Message used to cancel the previously submitted order
     */
    ORDER_CANCEL(6, "Message used to cancel the previously submitted order"),

    /**
     * The message is a response to an order cancel request and contains information about its execution, in particular whether the order to cancel was found or not
     */
    ORDER_CANCEL_RESPONSE(7, "The message is a response to an order cancel request and contains information about its execution, in particular whether the order to cancel was found or not"),

    /**
     * Message used to modify the submitted order
     */
    ORDER_MODIFY(8, "Message used to modify the submitted order"),

    /**
     * The response message for an OrderModify
     */
    ORDER_MODIFY_RESPONSE(9, "The response message for an OrderModify"),

    /**
     * Message used to cancel multiple existing orders
     */
    ORDER_MASS_CANCEL(29, "Message used to cancel multiple existing orders"),

    /**
     * Response to message used to cancel multiple existing orders
     */
    ORDER_MASS_CANCEL_RESPONSE(30, "Response to message used to cancel multiple existing orders"),

    /**
     * The message used to report trades between counterparties (i.e. generated when two or more orders are matched)
     */
    ORDER_EXECUTE(10, "The message used to report trades between counterparties (i.e. generated when two or more orders are matched)"),

    /**
     * Mass Quote
     */
    MASS_QUOTE(24, "Mass Quote"),

    /**
     * The response to a MassQuote message
     */
    MASS_QUOTE_RESPONSE(25, "The response to a MassQuote message"),

    /**
     * Market Maker command request
     */
    MARKET_MAKER_COMMAND(32, "Market Maker command request"),

    /**
     * The response to the Market Maker command
     */
    MARKET_MAKER_COMMAND_RESPONSE(33, "The response to the Market Maker command"),

    /**
     * The information for the MM that one of the quotes has been crossed
     */
    REQUEST_FOR_EXECUTION(28, "The information for the MM that one of the quotes has been crossed"),

    /**
     * Message send during the IPO to the sell side or during the Tender Offer to the buy side
     */
    BID_OFFER_UPDATE(31, "Message send during the IPO to the sell side or during the Tender Offer to the buy side"),

    /**
     * Trade Capture Report - single side
     */
    TRADE_CAPTURE_REPORT_SINGLE(18, "Trade Capture Report - single side"),

    /**
     * Trade Capture Report - dual sided
     */
    TRADE_CAPTURE_REPORT_DUAL(19, "Trade Capture Report - dual sided"),

    /**
     * The message is a response to an Trade Capture Report message, containing the state of TCR execution
     */
    TRADE_CAPTURE_REPORT_RESPONSE(20, "The message is a response to an Trade Capture Report message, containing the state of TCR execution"),

    /**
     * Message used to inform about cancellation of previously accepted Trade
     */
    TRADE_BUST(23, "Message used to inform about cancellation of previously accepted Trade");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 2 -> Optional.of(LOGIN);
            case 3 -> Optional.of(LOGIN_RESPONSE);
            case 11 -> Optional.of(LOGOUT);
            case 14 -> Optional.of(LOGOUT_RESPONSE);
            case 12 -> Optional.of(CONNECTION_CLOSE);
            case 13 -> Optional.of(HEARTBEAT);
            case 15 -> Optional.of(REJECT);
            case 34 -> Optional.of(GAP_FILL);
            case 1 -> Optional.of(TEST);
            case 255 -> Optional.of(TEST_EVENT);
            case 35 -> Optional.of(TRADING_SESSION_STATUS);
            case 4 -> Optional.of(ORDER_ADD);
            case 5 -> Optional.of(ORDER_ADD_RESPONSE);
            case 6 -> Optional.of(ORDER_CANCEL);
            case 7 -> Optional.of(ORDER_CANCEL_RESPONSE);
            case 8 -> Optional.of(ORDER_MODIFY);
            case 9 -> Optional.of(ORDER_MODIFY_RESPONSE);
            case 29 -> Optional.of(ORDER_MASS_CANCEL);
            case 30 -> Optional.of(ORDER_MASS_CANCEL_RESPONSE);
            case 10 -> Optional.of(ORDER_EXECUTE);
            case 24 -> Optional.of(MASS_QUOTE);
            case 25 -> Optional.of(MASS_QUOTE_RESPONSE);
            case 32 -> Optional.of(MARKET_MAKER_COMMAND);
            case 33 -> Optional.of(MARKET_MAKER_COMMAND_RESPONSE);
            case 28 -> Optional.of(REQUEST_FOR_EXECUTION);
            case 31 -> Optional.of(BID_OFFER_UPDATE);
            case 18 -> Optional.of(TRADE_CAPTURE_REPORT_SINGLE);
            case 19 -> Optional.of(TRADE_CAPTURE_REPORT_DUAL);
            case 20 -> Optional.of(TRADE_CAPTURE_REPORT_RESPONSE);
            case 23 -> Optional.of(TRADE_BUST);
            default -> Optional.empty();
        };
    }
}
