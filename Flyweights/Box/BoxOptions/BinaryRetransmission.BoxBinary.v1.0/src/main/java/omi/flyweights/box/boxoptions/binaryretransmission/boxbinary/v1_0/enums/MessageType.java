package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Message Type (Refer to Section 3.1)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is used by Data Recipients to login to the TCP Retransmission Service.
     */
    LOGIN_MESSAGE((short) 1),

    /**
     * On successful login, BOX returns an acknowledgement to the Data Recipient.
     */
    LOGIN_ACKNOWLEDGEMENT_MESSAGE((short) 2),

    /**
     * This message is used by Data Recipients to logout from the TCP Retransmission Service.
     */
    LOGOUT_MESSAGE((short) 3),

    /**
     * This message acknowledges the successful logout of Data Recipient from the TCP Retransmission Service.
     */
    LOGOUT_ACKNOWLEDGEMENT_MESSAGE((short) 4),

    /**
     * This message is used by Data Recipient to request retransmission of messages by Retransmission Request Types.
     */
    RETRANSMISSION_REQUEST_MESSAGE((short) 5),

    /**
     * This message is to inform Data Recipients about the beginning of a Retransmission.
     */
    RETRANSMISSION_BEGIN_MESSAGE((short) 6),

    /**
     * This message is to inform Data Recipients about the End of a Retransmission.
     */
    RETRANSMISSION_END_MESSAGE((short) 7),

    /**
     * Indicates the last message number sent for each line of that trading slice.
     */
    RETRANSMISSION_LINE_STATUS_MESSAGE((short) 8),

    /**
     * The Heartbeat message is sent out if no messages are sent by BOX for more than one second after the broadcast has started.
     */
    HEARTBEAT_MESSAGE((short) 9),

    /**
     * This message will be sent to indicate that the day's transmission is complete.
     */
    END_OF_TRANSMISSION_MESSAGE((short) 11),

    /**
     * This message will be sent to indicate an error.
     */
    ERROR_MESSAGE((short) 12),

    /**
     * Non-FLEX Option Instrument
     */
    NON_FLEX_OPTION_INSTRUMENT_MESSAGE((short) 20),

    /**
     * FLEX Option Instrument
     */
    FLEX_OPTION_INSTRUMENT_MESSAGE((short) 21),

    /**
     * Complex Instrument with Non-FLEX Legs
     */
    COMPLEX_NON_FLEX_INSTRUMENT_MESSAGE((short) 25),

    /**
     * Complex Instrument with FLEX Legs
     */
    COMPLEX_FLEX_INSTRUMENT_MESSAGE((short) 26),

    /**
     * This message is used to disseminate the Opening Price on an Option instrument.
     */
    OPTION_OPENING_PRICE_MESSAGE((short) 58),

    /**
     * Option Market Depth Long
     */
    OPTION_MARKET_DEPTH_LONG_MESSAGE((short) 30),

    /**
     * Complex Market Depth Long
     */
    COMPLEX_MARKET_DEPTH_LONG_MESSAGE((short) 40),

    /**
     * Market Depth (MD) Short message is applicable to Options only
     */
    OPTION_MARKET_DEPTH_SHORT_MESSAGE((short) 32),

    /**
     * Option 2-Sided Quote - Long
     */
    OPTION_2_SIDED_QUOTE_LONG_MESSAGE((short) 50),

    /**
     * Complex 2-Sided Quote - Long
     */
    COMPLEX_2_SIDED_QUOTE_LONG_MESSAGE((short) 60),

    /**
     * Option 2-Sided Quote - Short
     */
    OPTION_2_SIDED_QUOTE_SHORT_MESSAGE((short) 52),

    /**
     * Option 1-Sided Quote Long
     */
    OPTION_1_SIDED_QUOTE_LONG_MESSAGE((short) 70),

    /**
     * Complex 1-Sided Quote Long
     */
    COMPLEX_1_SIDED_QUOTE_LONG_MESSAGE((short) 80),

    /**
     * Option 1-Sided Quote Short
     */
    OPTION_1_SIDED_QUOTE_SHORT_MESSAGE((short) 72),

    /**
     * This message is sent out to Data Recipients to request a quote on a given Product ID.
     */
    OPTION_REQUEST_FOR_QUOTE_MESSAGE((short) 59),

    /**
     * Option Trade
     */
    OPTION_TRADE_MESSAGE((short) 90),

    /**
     * Option Trade Cancel
     */
    OPTION_TRADE_CANCEL_MESSAGE((short) 91),

    /**
     * Complex Order Trade
     */
    COMPLEX_ORDER_TRADE_MESSAGE((short) 95),

    /**
     * Complex Order Trade Cancel
     */
    COMPLEX_ORDER_TRADE_CANCEL_MESSAGE((short) 96),

    /**
     * Option Auction
     */
    OPTION_AUCTION_MESSAGE((short) 100),

    /**
     * Option Exposition
     */
    OPTION_EXPOSITION_MESSAGE((short) 101),

    /**
     * Complex Order Auction
     */
    COMPLEX_ORDER_AUCTION_MESSAGE((short) 105),

    /**
     * Complex Order Exposition
     */
    COMPLEX_ORDER_EXPOSITION_MESSAGE((short) 106),

    /**
     * The trading status of Options on a given Underlying.
     */
    TRADING_STATUS_MESSAGE((short) 110);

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
