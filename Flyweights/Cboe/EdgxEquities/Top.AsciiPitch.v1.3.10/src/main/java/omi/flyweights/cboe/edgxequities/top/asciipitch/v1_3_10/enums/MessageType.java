package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.enums;

/**
 * Single ASCII byte identifying this packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Logon Message
     */
    LOGON_MESSAGE('L'),

    /**
     * Logon Rejected Message
     */
    LOGON_REJECTED_MESSAGE('J'),

    /**
     * Sent for every second for which at least one message is being generated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * Sent for every millisecond for which at least one message is being generated.
     */
    MILLISECONDS_MESSAGE('M'),

    /**
     * Logon Accepted Message
     */
    LOGON_ACCEPTED_MESSAGE('C'),

    /**
     * Expanded Spin Message
     */
    EXPANDED_SPIN_MESSAGE('s'),

    /**
     * Extended Spin Message
     */
    EXTENDED_SPIN_MESSAGE('S'),

    /**
     * Spin Done Message
     */
    SPIN_DONE_MESSAGE('D'),

    /**
     * Server Heartbeat Message
     */
    SERVER_HEARTBEAT_MESSAGE('H'),

    /**
     * Client Heartbeat Message
     */
    CLIENT_HEARTBEAT_MESSAGE('R'),

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Timestamp values will use the last Midnight Reference until another Time Reference message is received. The Timestamp field will contain the offset from the Trade Date of the Time Reference message.
     */
    TIME_REFERENCE_MESSAGE('Z'),

    /**
     * Expanded Bid Update Message
     */
    EXPANDED_BID_UPDATE_MESSAGE('E'),

    /**
     * Long Bid Update Message
     */
    LONG_BID_UPDATE_MESSAGE('B'),

    /**
     * Short Bid Update Message
     */
    SHORT_BID_UPDATE_MESSAGE('b'),

    /**
     * Extended Bid Update Message
     */
    EXTENDED_BID_UPDATE_MESSAGE('N'),

    /**
     * Expanded Ask Update Message
     */
    EXPANDED_ASK_UPDATE_MESSAGE('e'),

    /**
     * Long Ask Update Message
     */
    LONG_ASK_UPDATE_MESSAGE('A'),

    /**
     * Short Ask Update Message
     */
    SHORT_ASK_UPDATE_MESSAGE('a'),

    /**
     * Extended Ask Update Message
     */
    EXTENDED_ASK_UPDATE_MESSAGE('n'),

    /**
     * Expanded Two-Sided Update Message
     */
    EXPANDED_TWO_SIDED_UPDATE_MESSAGE('F'),

    /**
     * Long Two-Sided Update Message
     */
    LONG_TWO_SIDED_UPDATE_MESSAGE('U'),

    /**
     * Short Two-Sided Update Message
     */
    SHORT_TWO_SIDED_UPDATE_MESSAGE('u'),

    /**
     * Extended Two-Sided Update Message
     */
    EXTENDED_TWO_SIDED_UPDATE_MESSAGE('d'),

    /**
     * Expanded Trade Message
     */
    EXPANDED_TRADE_MESSAGE('f'),

    /**
     * Long Trade Message
     */
    LONG_TRADE_MESSAGE('V'),

    /**
     * Short Trade Message
     */
    SHORT_TRADE_MESSAGE('v'),

    /**
     * Extended Trade Message
     */
    EXTENDED_TRADE_MESSAGE('r'),

    /**
     * The Trading Status Message is used to indicate the current trading status of a security.
     */
    TRADING_STATUS_MESSAGE('t');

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
