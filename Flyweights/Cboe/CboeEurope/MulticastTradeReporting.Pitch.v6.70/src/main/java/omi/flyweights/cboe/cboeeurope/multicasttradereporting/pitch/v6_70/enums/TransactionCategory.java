package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * MMT Level 3.1 and 3.13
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
    NONE_OF_THE_ABOVE_APPLY('-'),

    /**
     * Exchange For Physicals Trade Give
     */
    EXCHANGE_FOR_PHYSICALS_TRADE_GIVE('H'),

    /**
     * None Of The Above Apply Give
     */
    NONE_OF_THE_ABOVE_APPLY_GIVE('G');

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
