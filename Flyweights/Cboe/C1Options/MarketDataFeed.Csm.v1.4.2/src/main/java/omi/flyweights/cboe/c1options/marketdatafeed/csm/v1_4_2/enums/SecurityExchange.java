package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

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
     * CFE/COF
     */
    CFECOF('F'),

    /**
     * Cboe2 Options
     */
    CBOE_2_OPTIONS('2');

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
