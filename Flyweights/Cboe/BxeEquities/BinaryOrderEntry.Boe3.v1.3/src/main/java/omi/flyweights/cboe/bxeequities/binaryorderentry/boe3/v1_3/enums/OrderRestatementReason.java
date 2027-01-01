package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Reason for an Order Restated message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRestatementReason {

    /**
     * A reserve/iceberg order has replenished its displayed quantity
     */
    RELOAD('L'),

    /**
     * The order's liquidity status has changed
     */
    LIQUIDITY('Q'),

    /**
     * The order's remainder was reduced to prevent a wash trade
     */
    WASH('W');

    private static final OrderRestatementReason[] BY_WIRE = new OrderRestatementReason[256];

    static {
        for (OrderRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderRestatementReason(char wire) {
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
    public static OrderRestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
