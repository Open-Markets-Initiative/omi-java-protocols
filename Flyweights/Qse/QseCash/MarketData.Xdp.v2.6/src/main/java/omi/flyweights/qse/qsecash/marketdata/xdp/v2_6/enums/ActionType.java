package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * This field identifies why the volume (size) at the (current order) price was modified
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionType {

    /**
     * New Order
     */
    NEW_ORDER('A'),

    /**
     * Deletion Of Order Identified By Order Id
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID('D'),

    /**
     * Deletion Of Order Identified By Order Id And All Preceding Orders
     */
    DELETION_OF_ORDER_IDENTIFIED_BY_ORDER_ID_AND_ALL_PRECEDING_ORDERS('P'),

    /**
     * Deletion Of All Orders For The Given Instrument Depending On The
     */
    DELETION_OF_ALL_ORDERS_FOR_THE_GIVEN_INSTRUMENT_DEPENDING_ON_THE('F'),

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
