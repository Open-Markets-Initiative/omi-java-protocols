package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums;

/**
 * Current trading state condition.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStateCondition {

    /**
     * Pause
     */
    PAUSE('P'),

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Active
     */
    ACTIVE(' ');

    private static final TradingStateCondition[] BY_WIRE = new TradingStateCondition[256];

    static {
        for (TradingStateCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStateCondition(char wire) {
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
    public static TradingStateCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
