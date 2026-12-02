package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums;

/**
 * securityMatchType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityMatchType {

    /**
     * Issuing/Buy Back Auction.
     */
    ISSUING_BUY_BACK_AUCTION((short) 8),

    /**
     * securityMatchType
     */
    NO_VALUE((short) 255);

    private static final SecurityMatchType[] BY_WIRE = new SecurityMatchType[256];

    static {
        for (SecurityMatchType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityMatchType(short wire) {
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
    public static SecurityMatchType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
