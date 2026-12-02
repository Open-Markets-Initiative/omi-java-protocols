package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Appears within the TCP spin response cycle (between Spin Response 'S' and 'E') and also on the UDP multicast feeds at the daily spin-out. Indicates the beginning of a spin message cycle.
     */
    START_OF_SPIN_MESSAGE((short) 11),

    /**
     * Appears within the TCP spin response cycle (between Spin Response 'S' and 'E') and also on the UDP multicast feeds at the daily spin-out. Indicates the end of a spin message cycle.
     */
    END_OF_SPIN_MESSAGE((short) 12),

    /**
     * Appears in the TCP spin response payload (and on all UDP channels). Sent at the start of each Overnight OTC IDQS trading session: Order Acceptance at 7:00 PM, Market Open at 8:00 PM, Market Close at 7:45 AM.
     */
    TRADING_SESSION_MESSAGE((short) 20),

    /**
     * Appears in the TCP spin response payload (and on all UDP channels). Provides basic security attribute information for all OTC equity securities.
     */
    SECURITY_MESSAGE((short) 9),

    /**
     * Appears in the TCP spin response payload during DOB replay. Indicates a new order added to the book.
     */
    ORDER_ADD_MESSAGE((short) 21),

    /**
     * Appears in the TCP spin response payload during DOB replay. Indicates an existing order has been modified.
     */
    ORDER_UPDATE_MESSAGE((short) 22),

    /**
     * Appears in the TCP spin response payload during DOB replay. Indicates an existing order has been deleted from the book.
     */
    ORDER_DELETE_MESSAGE((short) 23),

    /**
     * Appears in the TCP spin response payload during DOB replay. Published when all or some of the displayed quantity of a previously published order executes at the published price.
     */
    ORDER_EXECUTION_MESSAGE((short) 24),

    /**
     * Appears in the TCP spin response payload during DOB replay. Published when all or some of the displayed quantity of a previously published order executes at a price different than the published price.
     */
    ORDER_EXECUTION_WITH_PRICE_MESSAGE((short) 25),

    /**
     * Appears in the TCP spin response payload during DOB replay. Published when non-displayed quantity of a previously published reserve order executes or when an order executes that is less than Min Quote Size and does not currently have an active Order Add message.
     */
    TRADE_MESSAGE((short) 26),

    /**
     * Appears in the TCP spin response payload during TOB replay. Provides best bid and offer aggregated top-of-book.
     */
    TOP_OF_BOOK_MESSAGE((short) 27),

    /**
     * Appears in the TCP spin response payload. Not available in the Overnight TradingSession.
     */
    IMBALANCE_MESSAGE((short) 28),

    /**
     * System Recovery event. The first event (type 'S') instructs clients to prepare and reset caches; clients must clean all cached state. A second event (type 'B') indicates recovery begins, after which the system performs a spin for all symbols and open orders.
     */
    SYSTEM_RECOVERY_EVENT_MESSAGE((short) 74),

    /**
     * "l" (lowercase L). Logon message is the first message required to send to the server once a connection is established. At minimum, the firm and user id should be provided.
     */
    LOGIN_REQUEST_MESSAGE((short) 108),

    /**
     * "a". The Login Response Message is sent to a client's response to a TCP/IP Login Message. The status field is used to reflect an accepted login or the reason the session was not accepted. If login fails, the TCP/IP connection will be dropped.
     */
    LOGIN_RESPONSE_MESSAGE((short) 97),

    /**
     * "r". Request retransmission of a range of messages.
     */
    RETRANSMISSION_REQUEST_MESSAGE((short) 114),

    /**
     * "b". Response to a Retransmission Request. The replay server sends a heartbeat message every second. If the server replay response to a request takes too much time, then it is up to the client to either wait for a few heartbeats, or arbitrary time, then disconnect and send another replay request.
     */
    RETRANSMISSION_RESPONSE_MESSAGE((short) 98),

    /**
     * "s". Request a refresh spin of state from the server.
     */
    SPIN_REQUEST_MESSAGE((short) 115),

    /**
     * "c". The server will send a Spin Response ("c") with status Start of Spin ("S"). It will then transmit Trading Session, Security, Orders or TOB, etc., followed by another Spin Response ("c") with status End of Spin ("E"). Ignore any Heartbeat messages. Spin messages are always returned to the same TCP socket from where they originated.
     */
    SPIN_RESPONSE_MESSAGE((short) 99),

    /**
     * "t". Request an enhanced spin which includes a last-sequence-number marker for syncing real time data.
     */
    ENHANCED_SPIN_REQUEST_MESSAGE((short) 116),

    /**
     * "d". The server will send an Enhanced Spin Response ("d") with status Start of Spin ("S"). It will then transmit Trading Session, Security, Orders or TOB, etc., followed by another Enhanced Spin Response ("d") with status End of Spin ("E"). Ignore any Heartbeat messages. Spin messages are always returned to the same TCP socket from where they originated.
     */
    ENHANCED_SPIN_RESPONSE_MESSAGE((short) 100),

    /**
     * "h". After login successful, FI will send a client a heartbeat once every 60 seconds. If there is no heartbeat from client for more than 5 minutes, system will disconnect.
     */
    HEARTBEAT_MESSAGE((short) 104);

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
