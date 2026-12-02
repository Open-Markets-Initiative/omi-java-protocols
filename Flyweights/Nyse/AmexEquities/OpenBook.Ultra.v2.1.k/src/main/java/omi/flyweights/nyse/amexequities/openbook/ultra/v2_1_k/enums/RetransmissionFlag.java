package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_k.enums;

/**
 * Indicates whether this packet contains original, retransmitted, or refresh message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmissionFlag {

    /**
     * Original packet
     */
    ORIGINAL_PACKET((short) 1),

    /**
     * Retransmitted packet
     */
    RETRANSMITTED_PACKET((short) 2),

    /**
     * Refresh packet with more to come
     */
    REFRESH_PACKET((short) 5),

    /**
     * Last Refresh packet in a sequence
     */
    LAST_REFRESH_PACKET((short) 6);

    private static final RetransmissionFlag[] BY_WIRE = new RetransmissionFlag[256];

    static {
        for (RetransmissionFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetransmissionFlag(short wire) {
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
    public static RetransmissionFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
