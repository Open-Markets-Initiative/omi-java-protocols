package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums;

/**
 * Trade Type Explanation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Normal Trade, trade price matches both order prices
     */
    NORMAL('T'),

    /**
     * Crossing Normal Trade, trade price matches both order prices
     */
    CROSSING_NORMAL('t'),

    /**
     * Sweeping Trade, trade price matches resting order
     */
    SWEEPING('W'),

    /**
     * Crossing Sweeping Trade, trade price matches resting order
     */
    CROSSING_SWEEPING('w'),

    /**
     * Levelling Trade, trade price may be different than price of resting order(s)
     */
    LEVELLING('L'),

    /**
     * Crossing Levelling Trade, trade price may be different than price of resting order(s)
     */
    CROSSING_LEVELLING('l'),

    /**
     * Spread-to-Underlying trade (price is based on the order of the underlying future, relating to intra, inter or custom matching with an outright order)
     */
    SPREAD_TO_UNDERLYING('S'),

    /**
     * Crossing Spread-to-Underlying trade (price is based on the order of the underlying future, relating to intra, inter or custom matching with an outright order)
     */
    CROSSING_SPREAD_TO_UNDERLYING('s'),

    /**
     * Intra-Spread-to-Intra-Spread trade (price is based on the near contract’s prior day settlement)
     */
    INTRA_SPREAD('R'),

    /**
     * Crossing Intra-Spread-to-Intra-Spread trade (price is based on the near contract’s prior day settlement)
     */
    CROSSING_INTRA_SPREAD('r'),

    /**
     * Inter-Spread-to-Inter-Spread trade (price is based on the secondary’s contract’s prior day settlement)
     */
    INTER_SPREAD('Q'),

    /**
     * Crossing Inter-Spread-to-Inter-Spread trade (price is based on the secondary’s contract’s prior day settlement)
     */
    CROSSING_INTER_SPREAD('q'),

    /**
     * Custom-to-Custom trade
     */
    CUSTOM('U'),

    /**
     * Crossing Custom-to-Custom trade
     */
    CROSSING_CUSTOM('u');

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
