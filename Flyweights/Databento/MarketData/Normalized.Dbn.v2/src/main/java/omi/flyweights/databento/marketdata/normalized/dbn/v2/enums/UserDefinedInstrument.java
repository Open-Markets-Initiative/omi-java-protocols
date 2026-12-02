package omi.flyweights.databento.marketdata.normalized.dbn.v2.enums;

/**
 * Indicates if the instrument is user defined
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UserDefinedInstrument {

    /**
     * No
     */
    NO('N'),

    /**
     * Yes
     */
    YES('Y');

    private static final UserDefinedInstrument[] BY_WIRE = new UserDefinedInstrument[256];

    static {
        for (UserDefinedInstrument value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UserDefinedInstrument(char wire) {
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
    public static UserDefinedInstrument get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
