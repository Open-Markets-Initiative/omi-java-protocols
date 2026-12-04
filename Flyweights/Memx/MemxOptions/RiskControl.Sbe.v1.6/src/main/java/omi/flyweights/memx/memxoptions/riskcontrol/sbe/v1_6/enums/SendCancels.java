package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.enums;

/**
 * SendCancels
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SendCancels {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1),

    /**
     * SendCancels
     */
    NO_VALUE((short) 255);

    private static final SendCancels[] BY_WIRE = new SendCancels[256];

    static {
        for (SendCancels value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SendCancels(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SendCancels get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
