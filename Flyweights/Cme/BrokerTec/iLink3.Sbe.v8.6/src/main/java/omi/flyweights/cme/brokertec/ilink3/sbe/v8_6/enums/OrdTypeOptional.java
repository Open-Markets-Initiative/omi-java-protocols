package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * Order type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdTypeOptional {

    /**
     * Null
     */
    NULL('0'),

    /**
     * Market With Protection
     */
    MARKET_WITH_PROTECTION('1'),

    /**
     * Limit
     */
    LIMIT('2'),

    /**
     * Stop Limit
     */
    STOP_LIMIT('4'),

    /**
     * Market With Leftover As Limit
     */
    MARKET_WITH_LEFTOVER_AS_LIMIT('K');

    private static final OrdTypeOptional[] BY_WIRE = new OrdTypeOptional[256];

    static {
        for (OrdTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdTypeOptional(char wire) {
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
    public static OrdTypeOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
