package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.enums;

/**
 * Defines the SecurityExchange values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityExchange {

    /**
     * Cboe
     */
    CBOE('C'),

    /**
     * One Chicago – Not Supported
     */
    ONE_CHICAGO_NOT_SUPPORTED('O'),

    /**
     * CBSX – Not Supported
     */
    CBSX_NOT_SUPPORTED('W'),

    /**
     * CFE/COF – Not Supported
     */
    CFECOF_NOT_SUPPORTED('F'),

    /**
     * Cboe2 Options – Not Supported
     */
    CBOE_2_OPTIONS_NOT_SUPPORTED('2');

    private static final SecurityExchange[] BY_WIRE = new SecurityExchange[256];

    static {
        for (SecurityExchange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityExchange(char wire) {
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
    public static SecurityExchange get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
