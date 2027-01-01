package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Indicates if the issue is trading on a when issued basis
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WhenIssuedIndicator {

    /**
     * When Issued
     */
    WHEN_ISSUED('W'),

    /**
     * Not When Issued
     */
    NOT_WHEN_ISSUED(' ');

    private static final WhenIssuedIndicator[] BY_WIRE = new WhenIssuedIndicator[256];

    static {
        for (WhenIssuedIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WhenIssuedIndicator(char wire) {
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
    public static WhenIssuedIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
