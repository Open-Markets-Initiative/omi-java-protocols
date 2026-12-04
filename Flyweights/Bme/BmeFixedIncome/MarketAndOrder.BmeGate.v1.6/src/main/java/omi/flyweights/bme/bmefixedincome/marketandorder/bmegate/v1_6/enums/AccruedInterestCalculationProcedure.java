package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Accrued Interest Calculation Procedure
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccruedInterestCalculationProcedure {

    /**
     * Real Base
     */
    REAL_BASE('1');

    private static final AccruedInterestCalculationProcedure[] BY_WIRE = new AccruedInterestCalculationProcedure[256];

    static {
        for (AccruedInterestCalculationProcedure value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AccruedInterestCalculationProcedure(char wire) {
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
    public static AccruedInterestCalculationProcedure get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
