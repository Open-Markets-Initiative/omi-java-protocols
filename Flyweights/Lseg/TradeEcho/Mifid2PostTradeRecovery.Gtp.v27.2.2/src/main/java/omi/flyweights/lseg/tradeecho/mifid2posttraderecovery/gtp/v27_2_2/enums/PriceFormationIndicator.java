package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Price formation indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormationIndicator {

    /**
     * Plain Vanilla Trade
     */
    PLAIN_VANILLA_TRADE('P'),

    /**
     * Non Price Forming Trade
     */
    NON_PRICE_FORMING_TRADE('T'),

    /**
     * Trade Not Contributing To Price Discovery
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY('J'),

    /**
     * Pending Price
     */
    PENDING_PRICE('N'),

    /**
     * Price Is Not Applicable
     */
    PRICE_IS_NOT_APPLICABLE('Z');

    private static final PriceFormationIndicator[] BY_WIRE = new PriceFormationIndicator[256];

    static {
        for (PriceFormationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFormationIndicator(char wire) {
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
    public static PriceFormationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
