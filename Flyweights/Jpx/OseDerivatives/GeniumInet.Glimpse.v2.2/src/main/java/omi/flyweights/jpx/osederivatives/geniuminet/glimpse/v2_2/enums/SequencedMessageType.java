package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Provides data on the seconds when each message is disseminated.
     */
    SECONDS_MESSAGE('T'),

    /**
     * Provides detailed data about the series that can be traded on a given business day.
     */
    SERIES_INFORMATION_BASIC_MESSAGE('R'),

    /**
     * Provides detailed data about the legs of combination trading instruments that can be traded on a given trading day.
     */
    SERIES_INFORMATION_BASIC_COMBINATION_MESSAGE('M'),

    /**
     * Provides the tick size of a trading instrument.
     */
    TICK_SIZE_DATA_MESSAGE('L'),

    /**
     * Provides system event update data.
     */
    SYSTEM_EVENT_DATA_MESSAGE('S'),

    /**
     * Provides the trading status data of a trading instrument.
     */
    TRADING_STATUS_DATA_MESSAGE('O'),

    /**
     * Provides quote data related to a new order.
     */
    NEW_ORDER_MESSAGE('A'),

    /**
     * Provides an execution notice. The Order ID of the order which is already in the order book is set.
     */
    EXECUTION_NOTICE_MESSAGE('E'),

    /**
     * Provides an execution notice with trade information.
     */
    EXECUTION_NOTICE_WITH_TRADE_INFORMATION_MESSAGE('C'),

    /**
     * Provided when an order is deleted and does not exist in the order book.
     */
    DELETED_ORDER_MESSAGE('D'),

    /**
     * Provides the equilibrium price for the order reception hours.
     */
    EP_MESSAGE('Z'),

    /**
     * Sent after completing the transmission of snapshot data.
     */
    SNAPSHOT_COMPLETION_MESSAGE('G');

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
