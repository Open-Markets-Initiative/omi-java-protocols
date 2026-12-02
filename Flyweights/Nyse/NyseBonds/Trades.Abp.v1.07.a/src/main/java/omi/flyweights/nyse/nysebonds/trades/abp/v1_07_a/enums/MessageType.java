package omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums;

/**
 * Alpha character indicating the type of message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent to indicate a successful login. Carries the current version of ArcaTrade.
     */
    LOGIN_ACCEPTED_MESSAGE('Q'),

    /**
     * Sent when login fails authentication, the client does not log in within 30 seconds, no trade data feed was subscribed to, the sequence number was invalid, or no connections are available. The socket is closed afterwards.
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
     * Sent when an order partially trades or completely trades.
     */
    LAST_SALE_MESSAGE('X'),

    /**
     * Sent when trades are busted or corrected. The Event Code field says which.
     */
    TRADE_BUST_OR_CORRECTION_MESSAGE('U'),

    /**
     * Sent during day end processing with the final closing price and volume for a bond. The specification notes this message is not supported at the time of writing and will be implemented in a future release.
     */
    NYSE_BOND_CLOSING_PRICE_MESSAGE('Z');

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
