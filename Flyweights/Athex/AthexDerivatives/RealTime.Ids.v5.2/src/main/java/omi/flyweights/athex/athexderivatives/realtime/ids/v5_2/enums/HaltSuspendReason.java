package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The Reason for Halting or Suspending the Instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltSuspendReason {

    /**
     * Default value, no reason
     */
    NO_REASON(' '),

    /**
     * Exchange
     */
    EXCHANGE('E'),

    /**
     * Volatility Interrupter
     */
    VOLATILITY_INTERRUPTER('V');

    private static final HaltSuspendReason[] BY_WIRE = new HaltSuspendReason[256];

    static {
        for (HaltSuspendReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltSuspendReason(char wire) {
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
    public static HaltSuspendReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
