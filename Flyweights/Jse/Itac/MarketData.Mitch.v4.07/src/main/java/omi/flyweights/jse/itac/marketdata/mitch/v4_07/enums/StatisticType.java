package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Whether the price is an opening or a closing price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatisticType {

    /**
     * Opening Price
     */
    OPENING_PRICE('O'),

    /**
     * Closing Price
     */
    CLOSING_PRICE('C');

    private static final StatisticType[] BY_WIRE = new StatisticType[256];

    static {
        for (StatisticType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StatisticType(char wire) {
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
    public static StatisticType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
