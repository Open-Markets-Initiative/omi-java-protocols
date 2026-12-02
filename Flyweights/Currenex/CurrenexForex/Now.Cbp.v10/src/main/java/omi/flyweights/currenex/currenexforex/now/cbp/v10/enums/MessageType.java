package omi.flyweights.currenex.currenexforex.now.cbp.v10.enums;

/**
 * The type of message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Client initiates a session by submitting a Logon message to Currenex_NOW
     */
    LOGON_MESSAGE('A'),

    /**
     * Terminate a session by sending or receiving a Logout message
     */
    LOGOUT_MESSAGE('B'),

    /**
     * Keep-alive ping sent every 15 seconds; client must respond
     */
    HEART_BEAT_MESSAGE('C'),

    /**
     * Definition of a currency or metal instrument
     */
    INSTRUMENT_INFO('D'),

    /**
     * Acknowledge receipt of InstrumentInfo
     */
    INSTRUMENT_INFO_ACK_MESSAGE('E'),

    /**
     * Request market data for a specific instrument
     */
    SUBSCRIPTION_REQUEST_MESSAGE('X'),

    /**
     * Subscribe or unsubscribe all instruments at once
     */
    MASS_SUBSCRIPTION_REQUEST_MESSAGE('Y'),

    /**
     * Response to SubscriptionRequest
     */
    SUBSCRIPTION_REPLY_MESSAGE('G'),

    /**
     * Response to MassSubscriptionRequest
     */
    MASS_SUBSCRIPTION_REPLY_MESSAGE('Z'),

    /**
     * Depth of book updates up to 20 levels
     */
    DEPTH_OF_BOOK_MESSAGE('d'),

    /**
     * Latest trade versus liquidity
     */
    PAID_GIVEN_MESSAGE('k'),

    /**
     * Weighted average mid-rate with confidence factors
     */
    WAMR_WITH_CONFIDENCE_FACTOR_MESSAGE('r'),

    /**
     * Indicator of mid-rate activity windows
     */
    MID_ACTIVITY_INDICATOR_MESSAGE('x'),

    /**
     * Reject incorrectly formatted or invalid messages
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
