package omi.flyweights.txse.txseequities.seed.rake.v1_5.enums;

/**
 * Enum MarketOrderRejectedSelfMatchScope.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MarketOrderRejectedSelfMatchScope {

    /**
     * Match prevention applies to all orders from the same Member.
     */
    BY_MEMBER((byte) 0),

    /**
     * Match prevention applies to orders from the same Member with the same MPID.
     */
    BY_MPID((byte) 1),

    /**
     * Match prevention applies to orders from the same Member within the same Member Group.
     */
    BY_MEMBER_GROUP((byte) 2),

    /**
     * Match prevention applies to orders from the same Member with the same MPID and Member Group.
     */
    BY_MPID_AND_MEMBER_GROUP((byte) 3);

    private static final MarketOrderRejectedSelfMatchScope[] BY_WIRE = new MarketOrderRejectedSelfMatchScope[256];

    static {
        for (MarketOrderRejectedSelfMatchScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MarketOrderRejectedSelfMatchScope(byte wire) {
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
    public static MarketOrderRejectedSelfMatchScope get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
