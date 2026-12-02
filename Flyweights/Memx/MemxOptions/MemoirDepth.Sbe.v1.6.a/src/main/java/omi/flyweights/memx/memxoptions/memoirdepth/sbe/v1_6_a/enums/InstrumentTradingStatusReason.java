package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums;

/**
 * InstrumentTradingStatusReason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentTradingStatusReason {

    /**
     * None
     */
    NONE('X'),

    /**
     * Administrative
     */
    ADMINISTRATIVE('A');

    private static final InstrumentTradingStatusReason[] BY_WIRE = new InstrumentTradingStatusReason[256];

    static {
        for (InstrumentTradingStatusReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentTradingStatusReason(char wire) {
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
    public static InstrumentTradingStatusReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
