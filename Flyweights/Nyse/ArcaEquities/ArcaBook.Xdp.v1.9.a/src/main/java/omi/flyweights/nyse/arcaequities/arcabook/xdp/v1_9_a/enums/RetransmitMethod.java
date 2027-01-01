package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * This field identifies the Retransmission method for the symbol index mapping. Valid values:
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmitMethod {

    /**
     * retransmit via UDP
     */
    RETRANSMIT_VIA_UDP((short) 0);

    private static final RetransmitMethod[] BY_WIRE = new RetransmitMethod[256];

    static {
        for (RetransmitMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RetransmitMethod(short wire) {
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
    public static RetransmitMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
