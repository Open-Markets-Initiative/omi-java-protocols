package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.enums;

/**
 * C = Closing Price H = High Price L = Low Price O = Opening Price P = Previous Closing Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatisticType {

    /**
     * Closing Price
     */
    CLOSING_PRICE('C'),

    /**
     * High Price
     */
    HIGH_PRICE('H'),

    /**
     * Low Price
     */
    LOW_PRICE('L'),

    /**
     * Opening Price
     */
    OPENING_PRICE('O'),

    /**
     * Previous Closing Price
     */
    PREVIOUS_CLOSING_PRICE('P');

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
