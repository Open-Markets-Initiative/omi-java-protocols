package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates comparison type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComparisonType {

    /**
     * Indicates the change from base price for the day.
     */
    CHANGE_FROM_BASE_PRICE_FOR_THE_DAY('1'),

    /**
     * Indicates the change from the last price from the previous day.
     */
    CHANGE_FROM_THE_LAST_PRICE_FROM_THE_PREVIOUS_DAY(' ');

    private static final ComparisonType[] BY_WIRE = new ComparisonType[256];

    static {
        for (ComparisonType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComparisonType(char wire) {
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
    public static ComparisonType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
