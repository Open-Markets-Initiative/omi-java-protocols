package omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_15.enums;

/**
 * MMT Level 3.1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionCategory {

    /**
     * Plain Vanilla Trade
     */
    PLAIN_VANILLA_TRADE('P'),

    /**
     * Dark Trade
     */
    DARK_TRADE('D'),

    /**
     * Technical Trade
     */
    TECHNICAL_TRADE('T'),

    /**
     * Give Up Give In Trade
     */
    GIVE_UP_GIVE_IN_TRADE('G'),

    /**
     * Trade With Conditions
     */
    TRADE_WITH_CONDITIONS('F');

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
