package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates for which day the characteristics of the instrument will be effective
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodIndicator {

    /**
     * Morning Effective For The Current Day
     */
    MORNING_EFFECTIVE_FOR_THE_CURRENT_DAY('M'),

    /**
     * Evening Effective For The Next Trading Day
     */
    EVENING_EFFECTIVE_FOR_THE_NEXT_TRADING_DAY('E');

    private static final PeriodIndicator[] BY_WIRE = new PeriodIndicator[256];

    static {
        for (PeriodIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PeriodIndicator(char wire) {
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
    public static PeriodIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
