package omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums;

/**
 * SecurityAltIDSource
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityAltIdSource {

    /**
     * ISIN
     */
    ISIN('4'),

    /**
     * Exchange symbol
     */
    EXCHANGE_SYMBOL('8');

    private static final SecurityAltIdSource[] BY_WIRE = new SecurityAltIdSource[256];

    static {
        for (SecurityAltIdSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityAltIdSource(char wire) {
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
    public static SecurityAltIdSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
