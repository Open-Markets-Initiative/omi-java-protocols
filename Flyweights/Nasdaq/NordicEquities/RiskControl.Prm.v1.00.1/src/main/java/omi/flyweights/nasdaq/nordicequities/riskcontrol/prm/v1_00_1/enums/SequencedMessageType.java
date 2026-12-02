package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Provides the PRM API port's next expected user reference number
     */
    ACCOUNT_QUERY_RESPONSE_MESSAGE('Q'),

    /**
     * Indicates that the settings for a given PRM Account have been updated
     */
    ACCOUNT_SETTINGS_RESPONSE_MESSAGE('C'),

    /**
     * Indicates that an Order Book has been restricted or non-restricted for a given PRM Account
     */
    ORDER_BOOK_RESTRICTION_RESPONSE_MESSAGE('R'),

    /**
     * Indicates that a Market Segment has been restricted or non-restricted for a given PRM Account
     */
    MARKET_SEGMENT_RESTRICTION_RESPONSE_MESSAGE('S'),

    /**
     * Indicates that the Limit settings for a given PRM Account and Currency have been updated
     */
    LIMIT_SETTINGS_RESPONSE_MESSAGE('L'),

    /**
     * Indicates that the settings for a given PRM Account's currency have been updated
     */
    ACCOUNT_CURRENCY_SETTING_RESPONSE_MESSAGE('F'),

    /**
     * Indicates that an inbound message has been rejected
     */
    REJECT_MESSAGE('J'),

    /**
     * Indicates that the port's rate limit has been breached
     */
    API_PORT_RATE_BREACH_MESSAGE('P'),

    /**
     * Indicates that a PRM Account's rate limit has been breached
     */
    ACCOUNT_RATE_BREACH_MESSAGE('B'),

    /**
     * Indicates the current Accumulated Values for a PRM Account and Currency, sent after order or trade updates
     */
    ACCUMULATED_VALUES_MESSAGE('V');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
