package omi.flyweights.nasdaq.iseoptions.spreadtopofmarket.glimpse.v2_02.enums;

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
    COMPLEX_STRATEGY_DIRECTORY_MESSAGE('N'),

    /**
     * The options system uses this administrative message to indicate the current trading status of a strategy within the options market.
     */
    STRATEGY_TRADING_ACTION_MESSAGE('H'),

    /**
     * Whenever the best bid and ask position changes on both sides, the options system will send its best bid and ask update via the data feed for the affected strategy.
     */
    STRATEGY_BEST_BID_AND_ASK_UPDATE_MESSAGE('E'),

    /**
     * Whenever the best bid position changes but not the other side, the options system will send its best bid update via this feed for the affected strategy.
     */
    STRATEGY_BEST_BID_UPDATE_MESSAGE('c'),

    /**
     * Whenever the best ask position changes but not the other side, the options system will send its best ask update via this feed for the affected strategy.
     */
    STRATEGY_BEST_ASK_UPDATE_MESSAGE('d'),

    /**
     * The Snapshot message reflects the Top of Market Spread Feed sequence number at the time the GLIMPSE spin was requested.
     */
    SNAPSHOT_MESSAGE('M');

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
