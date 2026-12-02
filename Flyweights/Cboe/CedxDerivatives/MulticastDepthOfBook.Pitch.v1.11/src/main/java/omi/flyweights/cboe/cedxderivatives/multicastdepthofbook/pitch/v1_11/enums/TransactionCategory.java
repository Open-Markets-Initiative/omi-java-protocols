package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums;

/**
 * MMT Levels 3.1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionCategory {

    /**
     * Dark Trade
     */
    DARK_TRADE('D'),

    /**
     * Trade That Has Received Price Improvement
     */
    TRADE_THAT_HAS_RECEIVED_PRICE_IMPROVEMENT('R'),

    /**
     * Packaged Trade
     */
    PACKAGED_TRADE('Z'),

    /**
     * Exchange For Physicals Trade
     */
    EXCHANGE_FOR_PHYSICALS_TRADE('Y'),

    /**
     * None Of The Above Apply
     */
    NONE_OF_THE_ABOVE_APPLY('-');

    private static final TransactionCategory[] BY_WIRE = new TransactionCategory[256];

    static {
        for (TransactionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionCategory(char wire) {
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
    public static TransactionCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
