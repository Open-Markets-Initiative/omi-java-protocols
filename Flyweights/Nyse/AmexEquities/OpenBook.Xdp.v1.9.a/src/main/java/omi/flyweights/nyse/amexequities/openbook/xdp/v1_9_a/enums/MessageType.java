package omi.flyweights.nyse.amexequities.openbook.xdp.v1_9_a.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Order Book Add Order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    ADD_ORDER_MESSAGE(100),

    /**
     * Order Book Attribution Add Order message. Size of the message: NYSE 31 bytes, NYSE MKT 31 bytes, NYSE Arca 36 bytes.
     */
    ATTRIBUTED_ADD_ORDER_MESSAGE(107),

    /**
     * Sent when an order in the Order Book is modified: the price or the size of the order changes, or the order is routed to an away market with some shares remaining in the Order Book. The Order ID refers to the original order sent in the add order message. Size of the message: 31 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    MODIFY_ORDER_MESSAGE(101),

    /**
     * Sent when an order is taken off of the order book: the order is cancelled, expires, or is routed to an away market. Size of the message: 23 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    DELETE_ORDER_MESSAGE(102),

    /**
     * Order Book Execution message. With reason codes set to zero, a partial fill is followed by a modify message and a full fill by a delete message for the executed OrderID; with reason codes in use, only the execution message is sent, with reason code 7 (reduce the order's volume) or 3 (remove the order). Size of the message: 34 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    EXECUTION_MESSAGE(103),

    /**
     * Sent only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: 35 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    ADD_ORDER_REFRESH_MESSAGE(106),

    /**
     * Sent by NYSE Arca only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: NYSE 35 bytes, NYSE MKT 35 bytes, NYSE Arca 40 bytes.
     */
    ATTRIBUTED_ADD_ORDER_REFRESH_MESSAGE(108),

    /**
     * Imbalance message. Size of the message: 52 bytes (NYSE, NYSE MKT and NYSE Arca).
     */
    IMBALANCE_MESSAGE(105);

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
