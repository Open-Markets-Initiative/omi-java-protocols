package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Market Mechanism
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMechanism {

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('0'),

    /**
     * Off Book Messaging Trading
     */
    OFF_BOOK_MESSAGING_TRADING('1'),

    /**
     * Request For Quotes
     */
    REQUEST_FOR_QUOTES('6');

    private static final MarketMechanism[] BY_WIRE = new MarketMechanism[256];

    static {
        for (MarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMechanism(char wire) {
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
    public static MarketMechanism get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
