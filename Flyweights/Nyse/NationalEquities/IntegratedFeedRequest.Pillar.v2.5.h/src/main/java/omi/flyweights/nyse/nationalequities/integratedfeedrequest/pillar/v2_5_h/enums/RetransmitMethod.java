package omi.flyweights.nyse.nationalequities.integratedfeedrequest.pillar.v2_5_h.enums;

/**
 * The delivery method for the requested symbol index mapping information. Valid values: 0 - deliver via UDP.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmitMethod {

    /**
     * Deliver Via Udp
     */
    DELIVER_VIA_UDP((short) 0);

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
