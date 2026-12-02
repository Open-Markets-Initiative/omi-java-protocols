package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Broker/Dealer needs to report, as specified by the customer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderOrigination {

    /**
     * Order received from direct access customer (DEA)
     */
    DIRECT_ACCESS_CUSTOMER('5'),

    /**
     * Order received from foreign dealer equivalent (FDE)
     */
    FOREIGN_DEALER_EQUIVALENT('6'),

    /**
     * Order received from an execution-only service (OEO)
     */
    EXECUTION_ONLY_SERVICE('7');

    private static final OrderOrigination[] BY_WIRE = new OrderOrigination[256];

    static {
        for (OrderOrigination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderOrigination(char wire) {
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
    public static OrderOrigination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
