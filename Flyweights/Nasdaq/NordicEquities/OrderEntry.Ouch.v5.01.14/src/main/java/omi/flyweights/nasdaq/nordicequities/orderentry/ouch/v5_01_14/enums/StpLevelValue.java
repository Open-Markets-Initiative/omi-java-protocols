package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Scope of self trade prevention for the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StpLevelValue {

    /**
     * Mpid And Trader
     */
    MPID_AND_TRADER('1'),

    /**
     * Mpid
     */
    MPID('2'),

    /**
     * Specified Trader Group
     */
    SPECIFIED_TRADER_GROUP('3');

    private static final StpLevelValue[] BY_WIRE = new StpLevelValue[256];

    static {
        for (StpLevelValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StpLevelValue(char wire) {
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
    public static StpLevelValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
