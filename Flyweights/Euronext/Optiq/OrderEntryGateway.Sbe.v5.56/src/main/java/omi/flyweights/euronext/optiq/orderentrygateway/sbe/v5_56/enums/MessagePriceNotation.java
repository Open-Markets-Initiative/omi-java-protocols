package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums;

/**
 * messagePriceNotation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessagePriceNotation {

    /**
     * Price
     */
    PRICE((short) 1),

    /**
     * Spread_in_basis_points
     */
    SPREAD_IN_BASIS_POINTS((short) 2),

    /**
     * Spread
     */
    SPREAD((short) 3),

    /**
     * messagePriceNotation
     */
    NO_VALUE((short) 255);

    private static final MessagePriceNotation[] BY_WIRE = new MessagePriceNotation[256];

    static {
        for (MessagePriceNotation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessagePriceNotation(short wire) {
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
    public static MessagePriceNotation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
