package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * When the order is accepted by the BMV central system, this message is disseminated to the relevant media.
     */
    ORDER_ADITION_MESSAGE(16707),

    /**
     * The message is disseminated as soon as there is a match in the BMV's electronic system.
     */
    EXECUTION_OF_ORDERS_MESSAGE(17219),

    /**
     * This message indicates the fully elimination of an order in the trading floor
     */
    ORDER_CANCELLATION_MESSAGE(17475),

    /**
     * Message sent when the order modifies any of its data, the system assigns it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date, and Folio, and the new priority assignment in the electronic book appears in the New Date and Folio fields.
     */
    ORDER_CHANGE_MESSAGE(17987);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
