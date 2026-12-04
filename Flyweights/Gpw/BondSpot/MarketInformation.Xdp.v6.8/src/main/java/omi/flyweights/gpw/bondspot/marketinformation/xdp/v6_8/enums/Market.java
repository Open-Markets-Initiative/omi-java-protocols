package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Defines the market the instrument belongs to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * Primary Market
     */
    PRIMARY_MARKET('P'),

    /**
     * Parallel Market
     */
    PARALLEL_MARKET('R'),

    /**
     * New Connect Market Price Driven Market
     */
    NEW_CONNECT_MARKET_PRICE_DRIVEN_MARKET('Z'),

    /**
     * New Connect Marketorder Driven Market
     */
    NEW_CONNECT_MARKETORDER_DRIVEN_MARKET('C'),

    /**
     * Catalyst Regulated Market
     */
    CATALYST_REGULATED_MARKET('O'),

    /**
     * Catalyst Aso
     */
    CATALYST_ASO('N');

    private static final Market[] BY_WIRE = new Market[256];

    static {
        for (Market value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Market(char wire) {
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
    public static Market get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
