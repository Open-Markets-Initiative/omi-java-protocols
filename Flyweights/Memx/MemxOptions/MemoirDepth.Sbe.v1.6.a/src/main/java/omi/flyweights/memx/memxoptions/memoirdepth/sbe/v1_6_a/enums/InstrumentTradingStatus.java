package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums;

/**
 * InstrumentTradingStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentTradingStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Trading
     */
    TRADING('T');

    private static final InstrumentTradingStatus[] BY_WIRE = new InstrumentTradingStatus[256];

    static {
        for (InstrumentTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentTradingStatus(char wire) {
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
    public static InstrumentTradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
