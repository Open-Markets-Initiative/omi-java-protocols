package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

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
     * Instrument_identifier
     */
    INSTRUMENT_IDENTIFIER('8'),

    /**
     * SecurityAltIDSource
     */
    NO_VALUE('0');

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
