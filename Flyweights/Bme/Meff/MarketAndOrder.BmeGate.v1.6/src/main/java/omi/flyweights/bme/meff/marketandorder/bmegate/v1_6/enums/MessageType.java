package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Message type. Section 3.3 assigns the message code of the equivalent Fix protocol message where there is one, so Logon is 0x41, and gives the rest a hexadecimal value below 0x20 or at or above 0x80
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Logon Response message is used by the Server to accept a new session. In this message the sequence number will always be 0
     */
    LOGON_RESPONSE_MESSAGE((short) 8),

    /**
     * The Logout message is used by the Server to notify the end of a session, whether it is solicited or unsolicited. It may also be the answer to a failed logon attempt (see Logon message)
     */
    LOGOUT_RESPONSE_MESSAGE((short) 11),

    /**
     * The Heartbeat message is used by the Server to indicate that the communication is active. In the Heartbeat message, the SequenceNumber of the previously received message will be repeated
     */
    HEARTBEAT_MESSAGE((short) 48),

    /**
     * Message sent by the server with information about the connectivity between the Server and the central systems. In the Network Status message, the SequenceNumber of the previously received message will be repeated
     */
    NETWORK_STATUS_MESSAGE((short) 10),

    /**
     * The Logon message is used to start a session by the client application
     */
    LOGON_MESSAGE((short) 65),

    /**
     * The Logout message is used by the client application to request the end of a session
     */
    LOGOUT_MESSAGE((short) 53),

    /**
     * It may be sent by the server to inform about the rejection of an unsupported or syntactically incorrect message. In the Reject message, the SequenceNumber of the previously received message will be repeated
     */
    REJECT_MESSAGE((short) 13),

    /**
     * Sent by the server to inform about the session status in each Trading Mode
     */
    TRADING_SESSION_STATUS_MESSAGE((short) 104),

    /**
     * Used by the Server to communicate a Market Surveillance or system-wide text message
     */
    NEWS_MESSAGE((short) 66),

    /**
     * Message sent by the server for cancelling previously defined securities
     */
    SECURITY_LIST_CANCELLATION_REPORT_MESSAGE((short) 120),

    /**
     * Message sent by the server to inform about closing prices and other statistics
     */
    STATISTICS_MESSAGE((short) 132),

    /**
     * Message sent by the server to provide the definition of one security. It shares the same layout as the Security List Update Report message, but with a different Message Type
     */
    SECURITY_LIST_MESSAGE((short) 121),

    /**
     * Message sent by the server for reporting updates, during the session, to the security definition
     */
    SECURITY_LIST_UPDATE_REPORT_MESSAGE((short) 128),

    /**
     * Message sent by the server to inform on the status of one security
     */
    SECURITY_STATUS_MESSAGE((short) 102),

    /**
     * Message sent by the server in the Derivatives environment to inform about the status a Family of products
     */
    FAMILY_STATUS_MESSAGE((short) 137),

    /**
     * Message sent by the UDP full-depth server whenever the information about order prices must be reset. In particular, it is sent by the server when the trading mode changes from auction to open market and vice versa
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 129),

    /**
     * Used by the Server to communicate information about all active visible orders. During a session, any order is uniquely identified by the SecondaryOrderID
     */
    ORDER_MARKET_PRE_TRANSPARENCY_INFORMATION_MESSAGE((short) 3),

    /**
     * Used by the Server to communicate information about active quotes. In a session, a Quote is univoquely identified by its two orders: SecurityCode and SecondaryOrderID (buy order) and SecondaryOrderID2 (sell order)
     */
    QUOTE_MARKET_PRE_TRANSPARENCY_INFORMATION_MESSAGE((short) 7),

    /**
     * Used by the Server to communicate information order cancellation. The same message is used in Full-Depth data feeds (for order cancellations of any user), in the Order Entry Server (for cancellations of user orders) and in the Market &amp; Order Server (for order cancellations of any user)
     */
    ORDER_CANCELLATION_MARKET_MEMBER_MESSAGE((short) 1),

    /**
     * Used by the Server to communicate information about quote cancellation. The same message is used in Full-Depth data feeds (for quote cancellations of any user), in the Order Entry Server (for cancellations of user quotes) and in the Market &amp; Order Server (for quote cancellations of any user)
     */
    QUOTE_CANCELLATION_MARKET_MEMBER_MESSAGE((short) 5),

    /**
     * Used by the server to communicate trade information related to trades resulting from order matching in channels C/D and E/F. It is also used in channels A/B when the trade is the result of order matching at the end of an auction period (where only top-of-book information is shown)
     */
    TRADE_MARKET_POST_TRANSPARENCY_INFORMATION_TOP_OF_BOOK_MESSAGE((short) 16),

    /**
     * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. In this message, all fields with the suffix 2 refer to the sell order, and the ones without the suffix refer either to both legs or the buy order
     */
    TRADE_TRADE_AMENDMENT_OR_CANCELLATION_MESSAGE((short) 24),

    /**
     * Used by the server to communicate trade information related to trades resulting from order matching. The message also contains the situation in which the relevant orders will remain in the books
     */
    TRADE_MARKET_POST_TRANSPARENCY_INFORMATION_FULL_DEPTH_MESSAGE((short) 17),

    /**
     * Used by the Server to notify an indication of interest on a specific instrument. This functionality is available in Fixed Income and Derivatives
     */
    INDICATION_OF_INTEREST_MESSAGE((short) 54),

    /**
     * Used by the server to communicate price information about RFQs. The contents of the RFQID field match those of the field IOIID in the corresponding Indication of Interest message
     */
    RFQ_MARKET_PRE_TRANSPARENCY_INFORMATION_MESSAGE((short) 133),

    /**
     * Used by the UDP Servers to communicate Top-of-book price information during auctions. When there is an indicative match price, the fields BidPx1 and AskPx1 will have the same value
     */
    TOP_OF_BOOK_MESSAGE((short) 130),

    /**
     * Sent by the client to set default attributes for subsequent orders and quotes. Please note that in Fixed Income it is possible to enter orders on behalf of other members (AccountMember), based on the corresponding brokerage permissions
     */
    ORDER_AND_QUOTE_CLIENT_DATA_MESSAGE((short) 111),

    /**
     * Sent by the client in Derivatives to set attributes for delta protection
     */
    DELTA_PROTECTION_PARAMETERS_MESSAGE((short) 134),

    /**
     * Message sent by the client to enter a new order
     */
    SIMPLE_NEW_ORDER_MESSAGE((short) 68),

    /**
     * Message sent by the client to enter a new order and, at the same time, the values for the Client Data parmeters. Note that no ClientDataID may be assigned
     */
    SIMPLE_NEW_ORDER_WITH_CLIENT_DATA_MESSAGE((short) 69),

    /**
     * Message sent by the client to modify an order. The field OrderID must contain the client reference of the order that is to be modified
     */
    SIMPLE_ORDER_MODIFICATION_MESSAGE((short) 71),

    /**
     * Message sent by the client to modify an order. The field OrderID must contain the client reference of the order that is to be modified
     */
    SIMPLE_ORDER_MODIFICATION_WITH_CLIENT_DATA_MESSAGE((short) 72),

    /**
     * Message sent by the client to cancel an order. The field OrderID must contain a reference to the order that is to be cancelled
     */
    ORDER_CANCELLATION_REQUEST_MESSAGE((short) 70),

    /**
     * Message sent by the client application to create a new quote. A new quote by the same user on the same SecurityCode and with the same ClientDataID cancels the previous one
     */
    NEW_QUOTE_MESSAGE((short) 83),

    /**
     * Message sent by the client to modify a quote. Field ClientDataID is required in RF to identify a quote
     */
    QUOTE_MODIFICATION_REQUEST_MESSAGE((short) 97),

    /**
     * Message sent by the client to cancel a quote
     */
    QUOTE_CANCELLATION_REQUEST_MESSAGE((short) 90),

    /**
     * Message sent by the client to request the cancellation of multiple orders and or quotes, based on the specified selection criteria
     */
    MASS_ORDERQUOTE_CANCELLATION_MESSAGE((short) 113),

    /**
     * Sent by the server to confirm an Order and Quote Client Data Parameters message
     */
    ORDER_AND_QUOTE_CLIENT_DATA_PARAMETERS_ACK_NACK_MESSAGE((short) 135),

    /**
     * Sent by the server to confirm a Delta Protection Parameters message
     */
    DELTA_PROTECTION_PARAMETERS_ACK_NACK_MESSAGE((short) 136),

    /**
     * Sent by the server to inform about the order status. Please note that the first fields of this message are the same as the ones for Order Market Pre- Transparency Information (Msg Type = 0x03) (see section 5.4.12)
     */
    SIMPLE_ORDER_STATUS_MESSAGE((short) 2),

    /**
     * Sent by the server to inform about the status of a Quote
     */
    QUOTE_STATUS_MESSAGE((short) 6),

    /**
     * Sent by the server to inform about the rejection of a Simple order modification (MsgType = 0x47) or an Order cancellation request (MsgType = 0x46)
     */
    ORDER_CANCEL_REJECT_MESSAGE((short) 57),

    /**
     * Message reporting the completion of a valid mass order cancellation request. More than one message may be sent for a single RequestID
     */
    MASS_ORDERQUOTE_CANCELLATION_COMPLETION_MESSAGE((short) 114),

    /**
     * Message reporting the rejection of a mass order cancellation request. More than one message may be sent for a single RequestID
     */
    MASS_ORDERQUOTE_CANCELLATION_REJECT_MESSAGE((short) 115),

    /**
     * It may be sent by the server to inform about the rejection of a supported message that is syntactically correct in an unsupported situation
     */
    BUSINESS_MESSAGE_REJECT_MESSAGE((short) 106),

    /**
     * Sent by the server to inform about a trade where two orders of the user are involved both as Buyer and Seller
     */
    EXECUTION_PRIVATE_INFORMATION_2_LEGS_MESSAGE((short) 23),

    /**
     * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. The user is involved in the trade as Buyer. It is also sent to inform about the amendment or cancellation of whatever origin trade where the user is involved as Buyer. Shares the same layout as the next message
     */
    TRADE_TRADE_AMENDMENT_OR_CANCELLATION_1_LEG_BUY_PRIVATE_INFORMATION_MESSAGE((short) 26),

    /**
     * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. The user is involved in the trade as Seller
     */
    TRADE_TRADE_AMENDMENT_OR_CANCELLATION_1_LEG_SELL_PRIVATE_INFORMATION_MESSAGE((short) 28),

    /**
     * Sent by the server to inform about a trade produced due to any reason other than order matching, also to inform about trades produced due to order matching in a Dark pool. The user is involved in the trade both as Buyer and Seller
     */
    TRADE_TRADE_AMENDMENT_OR_CANCELLATION_2_LEGS_PRIVATE_INFORMATION_MESSAGE((short) 30),

    /**
     * Sent by the server to inform about a trade where the user is involved as Buyer. In the order where the member is not involved, only the market information is sent, so that the application can update the books
     */
    EXECUTION_PRIVATE_INFORMATION_1_LEG_BUY_MARKET_ORDER_MESSAGE((short) 19),

    /**
     * Sent by the server to inform about a trade where the user is involved as Seller. In the order where the member is not involved, only the market information is sent, so that the application can update the books
     */
    EXECUTION_PRIVATE_INFORMATION_1_LEG_SELL_MARKET_ORDER_MESSAGE((short) 21);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
