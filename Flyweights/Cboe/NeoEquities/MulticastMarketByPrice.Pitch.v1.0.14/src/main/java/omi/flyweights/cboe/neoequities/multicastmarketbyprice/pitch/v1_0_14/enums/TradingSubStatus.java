package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_14.enums;

/**
 * Current trading sub-status code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingSubStatus {

    /**
     * None
     */
    NONE(' '),

    /**
     * Closing Offset
     */
    CLOSING_OFFSET('C'),

    /**
     * Delayed
     */
    DELAYED('D'),

    /**
     * Imbalance
     */
    IMBALANCE('I'),

    /**
     * Halt Lift Schedule For Opening
     */
    HALT_LIFT_SCHEDULE_FOR_OPENING('O'),

    /**
     * Halt Lift Schedule For Re Opening
     */
    HALT_LIFT_SCHEDULE_FOR_RE_OPENING('R');

    private static final TradingSubStatus[] BY_WIRE = new TradingSubStatus[256];

    static {
        for (TradingSubStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingSubStatus(char wire) {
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
    public static TradingSubStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
