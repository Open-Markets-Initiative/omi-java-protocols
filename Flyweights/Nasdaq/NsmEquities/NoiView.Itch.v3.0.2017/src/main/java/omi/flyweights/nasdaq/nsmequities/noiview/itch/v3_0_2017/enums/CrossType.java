package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2017.enums;

/**
 * Denotes the type of Nasdaq cross for which the NOII message is being generated
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * NASDAQ Opening Cross.
     */
    OPENING_CROSS('O'),

    /**
     * NASDAQ Closing Cross.
     */
    CLOSING_CROSS('C'),

    /**
     * Intra-day Opening Cross for IPO and Halted/Paused securities
     */
    CROSS_HALTED_OR_PAUSED('H');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
