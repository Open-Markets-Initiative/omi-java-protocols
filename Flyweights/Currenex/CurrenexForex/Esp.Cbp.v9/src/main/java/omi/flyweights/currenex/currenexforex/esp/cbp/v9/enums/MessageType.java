package omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums;

/**
 * The type of message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * A MP initiates a session by submitting a Logon message to Currenex
     */
    LOGON('A'),

    /**
     * Currenex or a MP can terminate a session by sending a Logout message
     */
    LOGOUT('B'),

    /**
     * To ensure session integrity, Currenex sends a heartbeat message every fifteen seconds
     */
    HEARTBEAT('C'),

    /**
     * Included in the InstrumentInfo message is the InstrumentType, a free form instrument definition, and the InstrumentIndex used to request quotes and manage price updates
     */
    INSTRUMENT_INFO('D'),

    /**
     * A MP should respond to each received InstrumentInfo message with an InstrumentInfoAck message
     */
    INSTRUMENT_INFO_ACK('E'),

    /**
     * Currenex will stream ESP messages to a MP once it receives a SubscriptionRequest message for the pair
     */
    SUBSCRIPTION_REQUEST('F'),

    /**
     * Currenex responds to a SubscriptionRequest with a SubscriptionReply message
     */
    SUBSCRIPTION_REPLY('G'),

    /**
     * Price Message
     */
    PRICE_MESSAGE('H'),

    /**
     * Price Cancel
     */
    PRICE_CANCEL_MESSAGE('I'),

    /**
     * A MP can subscribe to TradeTicker messages by setting SubscribeToTicker=0 in the SubscriptionRequest message
     */
    TRADE_TICKER_MESSAGE('J'),

    /**
     * Included in the InstrumentInfo message is the InstrumentType, a free form instrument definition, and the InstrumentIndex used to request quotes and manage price updates
     */
    REJECT_MESSAGE('K');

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
