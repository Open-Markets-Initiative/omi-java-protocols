package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * statType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatType {

    /**
     * DAY_OPENING_PRICE
     */
    DAY_OPENING_PRICE('4'),

    /**
     * CLOSING_PRICE
     */
    CLOSING_PRICE('5'),

    /**
     * SETTLEMENT_PRICE
     */
    SETTLEMENT_PRICE('6'),

    /**
     * TRADING_SESSION_HIGH_PRICE
     */
    TRADING_SESSION_HIGH_PRICE('7'),

    /**
     * TRADING_SESSION_LOW_PRICE
     */
    TRADING_SESSION_LOW_PRICE('8'),

    /**
     * REFERENCE_PRICE
     */
    REFERENCE_PRICE('F'),

    /**
     * INDICATIVE_OPENING_PRICE
     */
    INDICATIVE_OPENING_PRICE('I');

    private static final StatType[] BY_WIRE = new StatType[256];

    static {
        for (StatType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StatType(char wire) {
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
    public static StatType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
