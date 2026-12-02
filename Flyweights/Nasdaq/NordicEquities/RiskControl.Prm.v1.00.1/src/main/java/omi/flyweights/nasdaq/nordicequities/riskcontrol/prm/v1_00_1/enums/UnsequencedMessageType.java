package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Returns the PRM API port's next expected user reference number
     */
    ACCOUNT_QUERY_MESSAGE('Q'),

    /**
     * Updates the settings for a given PRM Account
     */
    MODIFY_ACCOUNT_SETTINGS_MESSAGE('C'),

    /**
     * Marks an Order Book as restricted or non-restricted for a given PRM Account
     */
    MODIFY_ORDER_BOOK_RESTRICTION_MESSAGE('R'),

    /**
     * Marks a Market Segment as restricted or non-restricted for a given PRM Account
     */
    MODIFY_MARKET_SEGMENT_RESTRICTION_MESSAGE('S'),

    /**
     * Updates the Limit settings for a given PRM Account and Currency
     */
    MODIFY_LIMIT_SETTINGS_MESSAGE('L'),

    /**
     * Updates the settings for a given PRM Account's currency
     */
    MODIFY_ACCOUNT_CURRENCY_SETTING_MESSAGE('F');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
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
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
