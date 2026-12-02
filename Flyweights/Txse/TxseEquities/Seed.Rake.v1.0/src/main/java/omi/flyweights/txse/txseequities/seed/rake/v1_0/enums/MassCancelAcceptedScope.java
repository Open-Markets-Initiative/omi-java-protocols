package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Enum MassCancelAcceptedScope.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelAcceptedScope {

    /**
     * By Member Owned Sender Comps
     */
    BY_MEMBER_OWNED_SENDER_COMPS((byte) 0),

    /**
     * By Member Owned Mpids
     */
    BY_MEMBER_OWNED_MPIDS((byte) 1);

    private static final MassCancelAcceptedScope[] BY_WIRE = new MassCancelAcceptedScope[256];

    static {
        for (MassCancelAcceptedScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MassCancelAcceptedScope(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MassCancelAcceptedScope get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
