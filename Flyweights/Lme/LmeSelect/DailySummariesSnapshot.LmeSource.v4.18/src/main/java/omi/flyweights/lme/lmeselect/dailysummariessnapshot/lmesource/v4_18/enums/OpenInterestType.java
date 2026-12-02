package omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.enums;

/**
 * Type of open interest. The specification names this field Type; it is qualified here because the Reference FX Rate and Warrant Band messages give a Type of their own carrying different sets of values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenInterestType {

    /**
     * Exchange
     */
    EXCHANGE('E'),

    /**
     * Market
     */
    MARKET('M');

    private static final OpenInterestType[] BY_WIRE = new OpenInterestType[256];

    static {
        for (OpenInterestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenInterestType(char wire) {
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
    public static OpenInterestType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
