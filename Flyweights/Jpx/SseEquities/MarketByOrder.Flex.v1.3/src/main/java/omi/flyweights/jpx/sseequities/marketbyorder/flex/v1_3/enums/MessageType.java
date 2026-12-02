package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums;

/**
 * First byte of the tag identifying the message type used as dispatch key
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Provides information about the time of processing on the Trading Server to the nearest second. Always delivered at the time the information is generated, except for Reset and Communication Control. Only one tag is delivered per process and stored at the top of the first packet.
     */
    SECONDS_TIMESTAMP_MESSAGE('T'),

    /**
     * Provides information about the status of trading on a per-issue basis. Delivered when there is a change in the tag.
     */
    TRADING_STATUS_MESSAGE('O'),

    /**
     * Provides summary information about execution. Delivered when an execution occurs.
     */
    EXECUTION_SUMMARY_MESSAGE('K'),

    /**
     * Provides information about book registration. Delivered when a new order or modification order is registered.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Provides information about registered orders in case of Zaraba execution. Delivered when an execution occurs in Zaraba.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Provides information about registered orders in case of Itayose execution. Delivered when an execution occurs by the Itayose method or while an SQ or STQ is displayed.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Provides information about order deletion from the order book. Delivered when an order is deleted via a cancel order or a modification order or when a registered order expires.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * A tag requesting the resetting (i.e. cancellation) of all distributed information. When the user receives this tag, the user must clear all valid A tags.
     */
    RESET_MESSAGE('R'),

    /**
     * Provides information about communication control. Delivered when communication starts and ends, and in between at minute intervals.
     */
    COMMUNICATION_CONTROL_MESSAGE('L');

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
