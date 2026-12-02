package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * 0 = No routing arrangement in place; 1 = Routing arrangement in place
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingArrangementIndicator {

    /**
     * No routing arrangement in place
     */
    NO_ROUTING_ARRANGEMENT_IN_PLACE('0'),

    /**
     * Routing arrangement in place
     */
    ROUTING_ARRANGEMENT_IN_PLACE('1');

    private static final RoutingArrangementIndicator[] BY_WIRE = new RoutingArrangementIndicator[256];

    static {
        for (RoutingArrangementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingArrangementIndicator(char wire) {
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
    public static RoutingArrangementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
