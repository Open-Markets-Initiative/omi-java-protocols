package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Calculation Method
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CalculationMethod {

    /**
     * 30/360 (US-NASD)
     */
    THIRTY_360_US_NASD('0'),

    /**
     * Actual Actual
     */
    ACTUAL_ACTUAL('1'),

    /**
     * Actual 360
     */
    ACTUAL_360('2'),

    /**
     * Actual 365
     */
    ACTUAL_365('3'),

    /**
     * 30/360 (European)
     */
    THIRTY_360_EUROPEAN('4'),

    /**
     * If Days To Maturity 365 Actual 360 Else Actual 365
     */
    IF_DAYS_TO_MATURITY_365_ACTUAL_360_ELSE_ACTUAL_365('5');

    private static final CalculationMethod[] BY_WIRE = new CalculationMethod[256];

    static {
        for (CalculationMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CalculationMethod(char wire) {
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
    public static CalculationMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
