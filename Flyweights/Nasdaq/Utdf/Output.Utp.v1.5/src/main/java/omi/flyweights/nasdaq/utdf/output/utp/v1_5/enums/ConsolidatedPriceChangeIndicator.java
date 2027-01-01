package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Consolidated Price Change Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ConsolidatedPriceChangeIndicator {

    /**
     * No prices changed
     */
    NO_PRICES_CHANGED('0'),

    /**
     * Consolidated Last price changed
     */
    CONSOLIDATED_LAST_PRICE_CHANGED('1'),

    /**
     * Consolidated Low price changed
     */
    CONSOLIDATED_LOW_PRICE_CHANGED('2'),

    /**
     * Consolidated Last and Consolidated Low prices changed
     */
    CONSOLIDATED_LAST_AND_CONSOLIDATED_LOW_PRICES_CHANGED('3'),

    /**
     * Consolidated High price changed
     */
    CONSOLIDATED_HIGH_PRICE_CHANGED('4'),

    /**
     * Consolidated Last and Consolidated High prices changed
     */
    CONSOLIDATED_LAST_AND_CONSOLIDATED_HIGH_PRICES_CHANGED('5'),

    /**
     * Consolidated High and Consolidated Low prices changed
     */
    CONSOLIDATED_HIGH_AND_CONSOLIDATED_LOW_PRICES_CHANGED('6'),

    /**
     * All Consolidated prices changed
     */
    ALL_CONSOLIDATED_PRICES_CHANGED('7');

    private static final ConsolidatedPriceChangeIndicator[] BY_WIRE = new ConsolidatedPriceChangeIndicator[256];

    static {
        for (ConsolidatedPriceChangeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ConsolidatedPriceChangeIndicator(char wire) {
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
    public static ConsolidatedPriceChangeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
