package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Settlement period
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlPeriod {

    /**
     * T Plus 0
     */
    T_PLUS_0('0'),

    /**
     * T Plus 1
     */
    T_PLUS_1('1'),

    /**
     * T Plus 2
     */
    T_PLUS_2('2'),

    /**
     * T Plus 3
     */
    T_PLUS_3('3');

    private static final SettlPeriod[] BY_WIRE = new SettlPeriod[256];

    static {
        for (SettlPeriod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SettlPeriod(char wire) {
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
    public static SettlPeriod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
