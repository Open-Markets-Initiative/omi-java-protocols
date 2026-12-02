package omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums;

/**
 * Order Qualifier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderQualifier {

    /**
     * Opening Order
     */
    OPENING_ORDER('O'),

    /**
     * Implied Order
     */
    IMPLIED_ORDER('I'),

    /**
     * N/A
     */
    NA(' ');

    private static final OrderQualifier[] BY_WIRE = new OrderQualifier[256];

    static {
        for (OrderQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderQualifier(char wire) {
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
    public static OrderQualifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
