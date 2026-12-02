package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums;

/**
 * Receive GAP messages. Applicable only if 'Number of options classes requested' is greater than 000
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GapControl {

    /**
     * Will Receive Gap Messages
     */
    WILL_RECEIVE_GAP_MESSAGES('0'),

    /**
     * Will Not Receive Gap Messages
     */
    WILL_NOT_RECEIVE_GAP_MESSAGES('1');

    private static final GapControl[] BY_WIRE = new GapControl[256];

    static {
        for (GapControl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GapControl(char wire) {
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
    public static GapControl get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
