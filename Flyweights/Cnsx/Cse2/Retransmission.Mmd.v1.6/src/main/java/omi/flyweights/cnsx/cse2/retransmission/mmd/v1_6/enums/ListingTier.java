package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * Listing tier of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ListingTier {

    /**
     * No Tier
     */
    NO_TIER((short) 0),

    /**
     * Senior Tier
     */
    SENIOR_TIER((short) 1),

    /**
     * Venture Tier
     */
    VENTURE_TIER((short) 2);

    private static final ListingTier[] BY_WIRE = new ListingTier[256];

    static {
        for (ListingTier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ListingTier(short wire) {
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
    public static ListingTier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
