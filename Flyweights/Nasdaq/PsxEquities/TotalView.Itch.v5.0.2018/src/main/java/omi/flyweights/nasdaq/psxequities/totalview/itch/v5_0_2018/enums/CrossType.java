package omi.flyweights.nasdaq.psxequities.totalview.itch.v5_0_2018.enums;

/**
 * The Nasdaq PSX cross session for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * NASDAQ PSX Opening Cross.
     */
    OPENING_CROSS('O'),

    /**
     * NASDAQ PSX Closing Cross.
     */
    CLOSING_CROSS('C'),

    /**
     * Cross for IPO and halted / paused securities.
     */
    CROSS_HALTED_OR_PAUSED('H'),

    /**
     * NASDAQ PSX Cross Network: Intraday Cross and Post-Close Cross
     */
    INTRADAY_CROSS_AND_POST_CLOSE_CROSS('I');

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
