package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_a.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message is used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE((short) 49),

    /**
     * This is the message format that will be used to disseminate all security symbols traded on MIAX PEARL Equities for the current trading session. The Symbol ID sent in this message will be disseminated in Top of Market and Last Sale messages.
     */
    SYMBOL_UPDATE_MESSAGE((short) 1),

    /**
     * This is the message format that will be used to notify firms of the state changes of the system. This is a notification that applies to all symbols on the feed. Firms can use notifications as triggers in their system to ensure electronic synchronization of systems.
     */
    SYSTEM_STATE_MESSAGE((short) 83),

    /**
     * This message is used to notify firms of changes to the trading status of a particular security.
     */
    SECURITY_TRADING_STATUS_NOTIFICATION_MESSAGE((short) 4),

    /**
     * This message format is used to indicate that the MIAX PEARL Equities book for a symbol has been cleared of all orders.
     */
    SYMBOL_CLEAR_MESSAGE((short) 5),

    /**
     * This is the message format that will be used when a displayed order is received and added to MIAX PEARL Equities book. It includes an Order ID that is unique to the order across the exchange and across trading days.
     */
    ADD_ORDER_MESSAGE((short) 20),

    /**
     * This message format is used to publish price/size changes for an existing displayed order on MIAX PEARL Equities book.
     */
    MODIFY_ORDER_MESSAGE((short) 21),

    /**
     * This message format is used to indicate that a displayed order has been removed from the MIAX PEARL Equities book.
     */
    DELETE_ORDER_MESSAGE((short) 23),

    /**
     * This message format is used when a displayed order on the book executes in whole or in part. The execution is identified by a unique Trade ID that is unique across the exchange for the trading day. Subsequent partial executions of the order would be published with the same Order ID but different Trade ID.
     */
    ORDER_EXECUTION_MESSAGE((short) 24),

    /**
     * This message format is used to publish trade executions for orders not displayed on the book. Executions for orders routed and executed in another trading center and trade corrections are also published using this message.
     */
    TRADE_MESSAGE((short) 10),

    /**
     * This message format is used to publish cancellation of a trade which was previously published via an Order Execution Message or a Trade Message.
     */
    TRADE_CANCEL_MESSAGE((short) 11);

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
