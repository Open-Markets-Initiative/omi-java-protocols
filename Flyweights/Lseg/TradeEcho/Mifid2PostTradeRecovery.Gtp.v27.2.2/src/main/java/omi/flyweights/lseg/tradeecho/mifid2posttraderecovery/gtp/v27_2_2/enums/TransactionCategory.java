package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Transaction category short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionCategory {

    /**
     * Trade That Has Received Price Improvement
     */
    TRADE_THAT_HAS_RECEIVED_PRICE_IMPROVEMENT('R'),

    /**
     * Package Trade Excluding Exchange For Physicals
     */
    PACKAGE_TRADE_EXCLUDING_EXCHANGE_FOR_PHYSICALS('Z'),

    /**
     * Exchange For Physicals Trade
     */
    EXCHANGE_FOR_PHYSICALS_TRADE('Y'),

    /**
     * Rfmd Give Up Trade
     */
    RFMD_GIVE_UP_TRADE('G'),

    /**
     * Rfmd Give Up Trade And Exchange For Physicals Trade
     */
    RFMD_GIVE_UP_TRADE_AND_EXCHANGE_FOR_PHYSICALS_TRADE('H'),

    /**
     * None Apply
     */
    NONE_APPLY('-');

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
