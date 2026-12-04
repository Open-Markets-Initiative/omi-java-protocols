package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The system of events message is used to inform that an event has occurred, which needs to be of public domain.
     */
    EVENTS_SYSTEM_MESSAGE((short) 83),

    /**
     * Dollar Buy/Sell
     */
    DOLLAR_BUY_SELL_MESSAGE((short) 114),

    /**
     * Short sales balances per instrument
     */
    SHORT_SALES_BALANCES_PER_INSTRUMENT_MESSAGE((short) 115),

    /**
     * Capital Market Multiples
     */
    CAPITAL_MARKET_MULTIPLES_MESSAGE((short) 116),

    /**
     * Capitalization Rules
     */
    CAPITALIZATION_RULES_MESSAGE((short) 122);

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
