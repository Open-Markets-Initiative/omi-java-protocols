package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums;

/**
 * Defines the CtiCode values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CtiCode {

    /**
     * Cti 2
     */
    CTI_1('1'),

    /**
     * Cti 2
     */
    CTI_2('2'),

    /**
     * Cti 3
     */
    CTI_3('3'),

    /**
     * Cti 4
     */
    CTI_4('4');

    private static final CtiCode[] BY_WIRE = new CtiCode[256];

    static {
        for (CtiCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CtiCode(char wire) {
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
    public static CtiCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
