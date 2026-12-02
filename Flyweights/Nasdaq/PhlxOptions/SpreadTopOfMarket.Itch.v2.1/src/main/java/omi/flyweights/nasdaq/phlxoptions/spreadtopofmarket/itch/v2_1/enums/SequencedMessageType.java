package omi.flyweights.nasdaq.phlxoptions.spreadtopofmarket.itch.v2_1.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * A Complex Strategy Directory Message containing the strategy definition will be sent whenever a complex order is added in the system.
     */
    COMPLEX_STRATEGY_DIRECTORY_MESSAGE('s'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    STRATEGY_TRADING_ACTION_MESSAGE('H'),

    /**
     * The options system will continuously calculate its best bid and ask position for active strategies on the options market during the trading day.
     */
    STRATEGY_BEST_BID_AND_ASK_UPDATE_MESSAGE('E'),

    /**
     * Strategy Best bid OR ask update. Quote update bid side.
     */
    STRATEGY_BEST_BID_UPDATE_MESSAGE('c'),

    /**
     * Strategy Best bid OR ask update. Quote update ask side.
     */
    STRATEGY_BEST_ASK_UPDATE_MESSAGE('d'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete.
     */
    END_OF_REPLAY_SEQUENCE_MESSAGE('M');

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
