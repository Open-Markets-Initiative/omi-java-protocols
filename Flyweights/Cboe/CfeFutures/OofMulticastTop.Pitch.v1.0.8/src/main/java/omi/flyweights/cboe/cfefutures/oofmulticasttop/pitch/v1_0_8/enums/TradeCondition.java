package omi.flyweights.cboe.cfefutures.oofmulticasttop.pitch.v1_0_8.enums;

/**
 * (Space) =Normal trade O=Opening trade1 S = Spread trade1 B = Block trade 1Sent for simple (non-spread) symbols only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Normal Trade
     */
    NORMAL_TRADE(' '),

    /**
     * Sent for simple (non-spread) symbols only.
     */
    OPENING_TRADE('O'),

    /**
     * Sent for simple (non-spread) symbols only.
     */
    SPREAD_TRADE('S'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
