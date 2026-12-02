package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums;

/**
 * "C" = Call option, "P" = Put option, "N" = Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionType {

    /**
     * Call option
     */
    CALL_OPTION('C'),

    /**
     * Put option
     */
    PUT_OPTION('P'),

    /**
     * N/A
     */
    NA('N');

    private static final OptionType[] BY_WIRE = new OptionType[256];

    static {
        for (OptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionType(char wire) {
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
    public static OptionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
