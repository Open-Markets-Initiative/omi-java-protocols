package omi.flyweights.eurex.t7.eti.fbe.v13_0.enums;

/**
 * Defines the SideTrdSubTyp values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SideTrdSubTyp {

    /**
     * Block Trade
     */
    BLOCK_TRADE(2001),

    /**
     * Trade at Market
     */
    TRADE_AT_MARKET(2004),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final SideTrdSubTyp[] VALUES = values();

    private final int wire;

    SideTrdSubTyp(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SideTrdSubTyp get(int wire) {
        for (SideTrdSubTyp value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
