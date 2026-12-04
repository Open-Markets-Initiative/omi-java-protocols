package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * The request mode that this connection supports
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SupportedRequestMode {

    /**
     * Stream Mode
     */
    STREAM('S'),

    /**
     * Replay Mode
     */
    REPLAY('R'),

    /**
     * Snapshot Mode
     */
    SNAPSHOT_MODE('T');

    private static final SupportedRequestMode[] BY_WIRE = new SupportedRequestMode[256];

    static {
        for (SupportedRequestMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SupportedRequestMode(char wire) {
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
    public static SupportedRequestMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
