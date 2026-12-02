package omi.flyweights.nyse.arcaequities.arcabook.pillar.v2_1.enums;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * ArcaBook Add Order Message
     */
    ADD_ORDER_MESSAGE(100),

    /**
     * ArcaBook Modify Order Message
     */
    MODIFY_ORDER_MESSAGE(101),

    /**
     * ArcaBook Delete Order Message
     */
    DELETE_ORDER_MESSAGE(102),

    /**
     * ArcaBook Execution Message
     */
    EXECUTION_MESSAGE(103),

    /**
     * ArcaBook Imbalance Message
     */
    IMBALANCE_MESSAGE(105),

    /**
     * ArcaBook Add Order Refresh Message
     */
    ADD_ORDER_REFRESH_MESSAGE(106),

    /**
     * ArcaBook Attributed Add Order Message
     */
    ATTRIBUTED_ADD_ORDER_MESSAGE(107),

    /**
     * ArcaBook Attributed Add Order Refresh Message
     */
    ATTRIBUTED_ADD_ORDER_REFRESH_MESSAGE(108);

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
