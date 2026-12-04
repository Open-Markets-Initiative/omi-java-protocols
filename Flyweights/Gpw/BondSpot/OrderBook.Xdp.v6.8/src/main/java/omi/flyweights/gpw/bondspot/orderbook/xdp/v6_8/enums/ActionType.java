package omi.flyweights.gpw.bondspot.orderbook.xdp.v6_8.enums;

/**
 * This field identifies the type of operation on order book
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionType {

    /**
     * New Order
     */
    NEW_ORDER('A'),

    /**
     * Modification Of Existing Order Case Of Partial Fill
     */
    MODIFICATION_OF_EXISTING_ORDER_CASE_OF_PARTIAL_FILL('M'),

    /**
     * Deletion Of Order Identified By Order Id
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID('D'),

    /**
     * Deletion All Orders For One Instrument At The Start Of The Day Before The Order Book Retransmission
     */
    DELETION_ALL_ORDERS_FOR_ONE_INSTRUMENT_AT_THE_START_OF_THE_DAY_BEFORE_THE_ORDER_BOOK_RETRANSMISSION('F'),

    /**
     * Retransmission Of All Orders For The Given Instrument
     */
    RETRANSMISSION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT('Y');

    private static final ActionType[] BY_WIRE = new ActionType[256];

    static {
        for (ActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActionType(char wire) {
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
    public static ActionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
