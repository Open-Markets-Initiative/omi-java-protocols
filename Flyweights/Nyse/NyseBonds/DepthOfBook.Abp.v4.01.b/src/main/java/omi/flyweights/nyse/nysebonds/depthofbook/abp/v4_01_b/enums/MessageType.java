package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.enums;

/**
 * Alpha character indicating the type of message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent to indicate a successful login. Carries the current version of the Nyse ArcaBook protocol.
     */
    LOGIN_ACCEPTED_MESSAGE('Q'),

    /**
     * Sent when login fails authentication, the client does not log in within 5 seconds, no order data feed was subscribed to, the sequence number was invalid, no connections are available, or a timeout occurred. The socket is closed afterwards.
     */
    LOGIN_REJECTED_MESSAGE('R'),

    /**
     * Sent every 60 seconds during periods of client inactivity, so that firewalls do not time the connection out. The client must answer with a Heartbeat Response. There is no message body, and the header length is always zero.
     */
    HEARTBEAT_MESSAGE('H'),

    /**
     * Sent in response to a Test Request, echoing back any text the request carried.
     */
    TEST_RESPONSE_MESSAGE('S'),

    /**
     * Sent for a new open order. The Order Reference Number is unique per order book, while the Sequence Number is unique across all order books.
     */
    ADD_ORDER_MESSAGE('N'),

    /**
     * Sent when an order in a Nyse Bonds book is modified: its price or size changes, it is partially filled, or it is routed away with shares remaining. The Order Reference Number refers to the original Add Order.
     */
    MODIFY_ORDER_MESSAGE('C'),

    /**
     * Sent when an order is taken off the open order book because it was cancelled, expired, routed to an away market, or filled.
     */
    DELETE_ORDER_MESSAGE('K'),

    /**
     * Sent in response to orders submitted during pending auctions, at the conclusion of the Opening, Market Order and Closing Auctions, and for Halt Auctions. Total and market imbalance volumes are negative for a sell imbalance.
     */
    IMBALANCE_MESSAGE('W'),

    /**
     * Sent to indicate a special system event to an order book. The Event Code says what happened and the System Code which book is affected. Also carries the next sequence number subscribers should expect, which is generally the current one plus one but may restart at 1.
     */
    SYSTEM_EVENT_MESSAGE('Y');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
