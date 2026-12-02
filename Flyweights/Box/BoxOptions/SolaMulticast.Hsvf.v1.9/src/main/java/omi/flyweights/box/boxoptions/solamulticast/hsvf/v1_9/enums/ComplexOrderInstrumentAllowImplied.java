package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_9.enums;

/**
 * Complex Order Instrument support of Implied Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexOrderInstrumentAllowImplied {

    /**
     * No
     */
    NO('N'),

    /**
     * Continuous Implied
     */
    CONTINUOUS_IMPLIED('C'),

    /**
     * Snapshot Implied
     */
    SNAPSHOT_IMPLIED('S');

    private static final ComplexOrderInstrumentAllowImplied[] BY_WIRE = new ComplexOrderInstrumentAllowImplied[256];

    static {
        for (ComplexOrderInstrumentAllowImplied value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComplexOrderInstrumentAllowImplied(char wire) {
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
    public static ComplexOrderInstrumentAllowImplied get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
