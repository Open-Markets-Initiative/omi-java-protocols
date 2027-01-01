package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Settlement Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Level1 {

    /**
     * Regular Trade
     */
    REGULAR_TRADE('@'),

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Next Day
     */
    NEXT_DAY('N'),

    /**
     * Seller
     */
    SELLER('R'),

    /**
     * Yellow Flag
     */
    YELLOW_FLAG('Y'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final Level1[] BY_WIRE = new Level1[256];

    static {
        for (Level1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Level1(char wire) {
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
    public static Level1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
