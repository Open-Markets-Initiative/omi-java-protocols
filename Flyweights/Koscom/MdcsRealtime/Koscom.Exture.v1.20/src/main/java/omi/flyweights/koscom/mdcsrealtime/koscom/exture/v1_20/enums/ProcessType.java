package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * 1: normal 2: correction 3: cancellation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProcessType {

    /**
     * Normal
     */
    NORMAL('1'),

    /**
     * Correction
     */
    CORRECTION('2'),

    /**
     * Cancellation
     */
    CANCELLATION('3');

    private static final ProcessType[] BY_WIRE = new ProcessType[256];

    static {
        for (ProcessType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProcessType(char wire) {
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
    public static ProcessType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
