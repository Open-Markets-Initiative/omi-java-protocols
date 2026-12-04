package omi.flyweights.gpw.bondspot.orderbook.xdp.v6_8.enums;

/**
 * Type of Order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderType {

    /**
     * Market Order
     */
    MARKET_ORDER('1'),

    /**
     * Limit Order
     */
    LIMIT_ORDER('2'),

    /**
     * Market To Limit Order
     */
    MARKET_TO_LIMIT_ORDER('K'),

    /**
     * Peg Order
     */
    PEG_ORDER('P'),

    /**
     * Null (0x00), Not Provided Case Of Order Deletion Independently Of Reason
     */
    NOT_PROVIDED_CASE_OF_ORDER_DELETION_INDEPENDENTLY_OF_REASON('0');

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderType(char wire) {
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
    public static OrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
