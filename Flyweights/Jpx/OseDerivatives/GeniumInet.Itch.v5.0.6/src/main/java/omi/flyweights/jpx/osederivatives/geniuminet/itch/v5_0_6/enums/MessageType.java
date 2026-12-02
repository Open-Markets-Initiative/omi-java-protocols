package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent every second for which at least one ITCH message is being generated
     */
    SECONDS_MESSAGE('T'),

    /**
     * Disseminated for all active securities at start of day or intra-day.
     */
    ORDER_BOOK_DIRECTORY('R'),

    /**
     * Mapping between a combination orderbook and its leg orderbooks.
     */
    COMBINATION_ORDERBOOK_LEG('M'),

    /**
     * Information on a tick size for a price range.
     */
    TICK_SIZE_TABLE_ENTRY('L'),

    /**
     * Signals a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Relays information on state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * New order accepted (unattributed).
     */
    ADD_ORDER_NO_MPID('A'),

    /**
     * New order accepted (attributed).
     */
    ADD_ORDER_WITH_MPID('F'),

    /**
     * Sent whenever an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Sent when an order is executed at a price different than the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Sent whenever an existing order on the book has been modified. Note: Specification says this message is not used, but remains for future reference.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Sent whenever an order on the book is being deleted. There will be no remaining quantity.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * Execution details for normal match events involving non-displayable order types or cross trades.
     */
    TRADE_MESSAGE('P'),

    /**
     * Provides changes in equilibrium price during auctions.
     */
    EQUILIBRIUM_PRICE_UPDATE('Z');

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
