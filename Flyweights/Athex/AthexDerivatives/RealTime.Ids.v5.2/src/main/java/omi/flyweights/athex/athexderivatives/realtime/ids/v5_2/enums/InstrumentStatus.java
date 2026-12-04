package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The Instrument's status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatus {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Resumed, the beginning of an unscheduled Pre-call period
     */
    RESUMED('R');

    private static final InstrumentStatus[] BY_WIRE = new InstrumentStatus[256];

    static {
        for (InstrumentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentStatus(char wire) {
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
    public static InstrumentStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
