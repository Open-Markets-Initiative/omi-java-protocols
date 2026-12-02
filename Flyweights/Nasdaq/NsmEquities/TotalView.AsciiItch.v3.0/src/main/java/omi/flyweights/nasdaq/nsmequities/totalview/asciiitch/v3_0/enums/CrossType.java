package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_0.enums;

/**
 * The NASDAQ cross session for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * NASDAQ Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * NASDAQ Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Cross for IPO and halted securities
     */
    IPO_AND_HALTED_CROSS('H'),

    /**
     * NASDAQ Cross Network: Intraday Cross and Post-Close Cross. Cross Trade Message only.
     */
    CROSS_NETWORK('I'),

    /**
     * EMC Cross. Cross Trade Message only.
     */
    EMC_CROSS('E');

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
