package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * "Y" - sent back on the same TCP channel.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetranViaTcp {

    /**
     * "Y" - sent back on the same TCP channel.
     */
    SAME_TCP_CHANNEL((short) 89);

    private static final RetranViaTcp[] BY_WIRE = new RetranViaTcp[256];

    static {
        for (RetranViaTcp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetranViaTcp(short wire) {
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
    public static RetranViaTcp get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
