package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Market Data entry type, identifies the element
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpectrumMdEntryType {

    /**
     * Volume weighted average traded price
     */
    VWAP('9'),

    /**
     * Average traded price
     */
    TWAP('t');

    private static final SpectrumMdEntryType[] BY_WIRE = new SpectrumMdEntryType[256];

    static {
        for (SpectrumMdEntryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpectrumMdEntryType(char wire) {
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
    public static SpectrumMdEntryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
