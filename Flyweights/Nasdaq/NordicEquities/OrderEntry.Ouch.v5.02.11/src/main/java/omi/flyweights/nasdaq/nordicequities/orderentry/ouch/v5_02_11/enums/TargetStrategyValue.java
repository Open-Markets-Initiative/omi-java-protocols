package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * The target strategy of the PureStream order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TargetStrategyValue {

    /**
     * Rate 5 To 15 Percent
     */
    RATE_5_TO_15_PERCENT('0'),

    /**
     * Rate 5 To 30 Percent
     */
    RATE_5_TO_30_PERCENT('1'),

    /**
     * Rate 10 To 200 Percent
     */
    RATE_10_TO_200_PERCENT('5'),

    /**
     * Custom
     */
    CUSTOM('C');

    private static final TargetStrategyValue[] BY_WIRE = new TargetStrategyValue[256];

    static {
        for (TargetStrategyValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TargetStrategyValue(char wire) {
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
    public static TargetStrategyValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
