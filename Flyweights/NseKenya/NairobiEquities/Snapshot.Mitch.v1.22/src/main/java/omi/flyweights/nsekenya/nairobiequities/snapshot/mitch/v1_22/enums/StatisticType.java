package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Type of statistic.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatisticType {

    /**
     * Closing Price
     */
    CLOSING_PRICE('C'),

    /**
     * Opening Price
     */
    OPENING_PRICE('O'),

    /**
     * Previous Close
     */
    PREVIOUS_CLOSE('P');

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
