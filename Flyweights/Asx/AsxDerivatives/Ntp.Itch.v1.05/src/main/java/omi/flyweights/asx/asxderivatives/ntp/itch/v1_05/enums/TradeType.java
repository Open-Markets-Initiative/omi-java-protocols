package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Nature of the match
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * an outright to outright trade
     */
    NORMAL_TRADE('T'),

    /**
     * an outright to outright cross
     */
    NORMAL_CROSS('t'),

    /**
     * Trade price may be different than price of resting order
     */
    AUCTION_TRADE('L'),

    /**
     * Trade price may be different than price of resting order
     */
    AUCTION_CROSS('l'),

    /**
     * Price is based on the order price of an underlying order book relating to intra-spread, inter-spread, or user defined combination matching with an outright order
     */
    COMBINATION_TO_UNDERLYING_TRADE('S'),

    /**
     * Price is based on the order price of an underlying order book relating to intra-spread, inter-spread, or user defined combination matching with an outright order
     */
    COMBINATION_TO_UNDERLYING_CROSS('s'),

    /**
     * Trade price is based on the current indicative pricing from the underlying order book
     */
    COMBINATION_TO_COMBINATION_TRADE('R'),

    /**
     * Cross price is based on the current indicative pricing from the underlying order book
     */
    COMBINATION_TO_COMBINATION_CROSS('r'),

    /**
     * Indicates an Average Price Type combination order has matched with another Average Price Type combination order
     */
    STRIP_TO_STRIP_TRADE('A'),

    /**
     * Indicates an Average Price Type combination order has matched with another Average Price Type combination order
     */
    STRIP_TO_STRIP_CROSS('a'),

    /**
     * Indicates an Average Price Type combination order has matched with an outright order
     */
    STRIP_TO_OUTRIGHT_TRADE('B'),

    /**
     * Indicates an Average Price Type combination order has matched with an outright order
     */
    STRIP_TO_OUTRIGHT_CROSS('b');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
