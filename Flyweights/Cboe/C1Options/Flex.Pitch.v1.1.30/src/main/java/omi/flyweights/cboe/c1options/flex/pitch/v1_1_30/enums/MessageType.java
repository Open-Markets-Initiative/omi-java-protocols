package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed.
     */
    TIME_REFERENCE_MESSAGE((short) 177),

    /**
     * A Time message is immediately generated and sent when there is a FLEX event for a given clock second.
     */
    TIME_MESSAGE((short) 32),

    /**
     * A FLEX Instrument Definition message represents an instrument that is available to place orders.
     */
    FLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 156),

    /**
     * A Complex FLEX Instrument Definition message represents a complex instrument that is available to place orders.
     */
    COMPLEX_FLEX_INSTRUMENT_DEFINITION_MESSAGE((short) 155),

    /**
     * Auction Notification messages are used to disseminate order details of a FLEX Auction.
     */
    AUCTION_NOTIFICATION_MESSAGE((short) 173),

    /**
     * DAC Auction Notification messages are used to disseminate order details of a DAC FLEX Auction.
     */
    DAC_AUCTION_NOTIFICATION_MESSAGE((short) 221),

    /**
     * Auction Cancel messages are used to disseminate the cancellation of an earlier Auction Notification message.
     */
    AUCTION_CANCEL_MESSAGE((short) 174),

    /**
     * Auction Trade messages are used to disseminate executions resulting from an auction.
     */
    AUCTION_TRADE_MESSAGE((short) 175),

    /**
     * The Trade message provides information about executions of FLEX orders on the Cboe Options trading floor.
     */
    TRADE_LONG_MESSAGE((short) 42),

    /**
     * The Trade (short) message provides information about executions of FLEX orders on the Cboe Options trading floor.
     */
    TRADE_SHORT_MESSAGE((short) 43),

    /**
     * The DAC Trade message provides information about executions of Delta Adjusted at Close (DAC) FLEX orders on the Cboe Options trading floor.
     */
    DAC_TRADE_MESSAGE((short) 54),

    /**
     * The Trade Break message is sent whenever a FLEX options execution on Cboe is broken.
     */
    TRADE_BREAK_MESSAGE((short) 44),

    /**
     * A Symbol Mapping message is used to map the 6 character multicast feed symbol field to an OSI symbol and Underlying.
     */
    SYMBOL_MAPPING_MESSAGE((short) 46),

    /**
     * The Trading Status message is used to indicate the current trading status of a FLEX options instrument.
     */
    TRADING_STATUS_MESSAGE((short) 49),

    /**
     * The End of Session message is sent for each unit when the unit shuts down.
     */
    END_OF_SESSION_MESSAGE((short) 45);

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
