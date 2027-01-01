package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * OrderRestriction
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRestriction {

    /**
     * MarketMaker
     */
    MARKET_MAKER((byte) 5),

    /**
     * OrderRestriction
     */
    NO_VALUE((byte) -128);

    private static final OrderRestriction[] BY_WIRE = new OrderRestriction[256];

    static {
        for (OrderRestriction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrderRestriction(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderRestriction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
