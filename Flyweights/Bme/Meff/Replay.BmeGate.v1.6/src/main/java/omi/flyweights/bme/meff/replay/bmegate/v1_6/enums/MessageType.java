package omi.flyweights.bme.meff.replay.bmegate.v1_6.enums;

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
     * Message sent by the client application to request the replay of some specific UDP messages through the TCP Replay channel
     */
    REPLAY_REQUEST_MESSAGE((short) 9),

    /**
     * Message sent by the Replay Server as an inmediate answer to a Replay Request (Msg Type = 0x09). In this message the sequence number will always be 0
     */
    REPLAY_REQUEST_ACK_NACK_MESSAGE((short) 12),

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
    TOP_OF_BOOK_MESSAGE((short) 130);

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
