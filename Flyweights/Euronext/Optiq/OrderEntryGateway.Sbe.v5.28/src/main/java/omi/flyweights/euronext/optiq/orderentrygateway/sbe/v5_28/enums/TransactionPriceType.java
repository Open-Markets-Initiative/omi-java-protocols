package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.enums;

/**
 * transactionPriceType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionPriceType {

    /**
     * Plain_Vanilla_Trade
     */
    PLAIN_VANILLA_TRADE((short) 1),

    /**
     * Non_Price_Forming_Trade
     */
    NON_PRICE_FORMING_TRADE((short) 2),

    /**
     * Trade_Not_Contributing_to_Price_Discovery_Process
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY_PROCESS((short) 3),

    /**
     * Dark_Trade
     */
    DARK_TRADE((short) 4),

    /**
     * transactionPriceType
     */
    NO_VALUE((short) 255);

    private static final TransactionPriceType[] BY_WIRE = new TransactionPriceType[256];

    static {
        for (TransactionPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TransactionPriceType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TransactionPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
