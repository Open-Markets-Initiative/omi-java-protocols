package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums;

/**
 * N = Future Options auto electronic trade - Electronic execution of a multi leg future/options order traded on the complex book M = Future Options auction trade - Electronic execution of a multi leg future/options order traded in a two sided auction P = Future Options cross - Electronic execution of a multi leg future/options order traded in a two sided crossing mechanism that does not go through an exposure period
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Electronic execution of a multi leg future/options order traded on the complex book
     */
    FUTURE_OPTIONS_AUTO_ELECTRONIC_TRADE('N'),

    /**
     * Electronic execution of a multi leg future/options order traded in a two sided auction
     */
    FUTURE_OPTIONS_AUCTION_TRADE('M'),

    /**
     * Electronic execution of a multi leg future/options order traded in a two sided crossing mechanism that does not go through an exposure period
     */
    FUTURE_OPTIONS_CROSS('P');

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
