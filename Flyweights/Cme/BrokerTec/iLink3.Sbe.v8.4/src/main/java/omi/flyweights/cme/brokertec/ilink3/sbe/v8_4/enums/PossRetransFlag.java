package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums;

/**
 * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PossRetransFlag {

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final PossRetransFlag[] BY_WIRE = new PossRetransFlag[256];

    static {
        for (PossRetransFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PossRetransFlag(short wire) {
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
    public static PossRetransFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
