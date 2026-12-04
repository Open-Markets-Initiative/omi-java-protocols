package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.enums;

/**
 * Defines the OptionStrikeCurrency values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionStrikeCurrency {

    /**
     * Us Dollar
     */
    US_DOLLAR('U'),

    /**
     * Na When Instrument Type Not Equal To O
     */
    NA_WHEN_INSTRUMENT_TYPE_NOT_EQUAL_TO_O('N');

    private static final OptionStrikeCurrency[] BY_WIRE = new OptionStrikeCurrency[256];

    static {
        for (OptionStrikeCurrency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionStrikeCurrency(char wire) {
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
    public static OptionStrikeCurrency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
