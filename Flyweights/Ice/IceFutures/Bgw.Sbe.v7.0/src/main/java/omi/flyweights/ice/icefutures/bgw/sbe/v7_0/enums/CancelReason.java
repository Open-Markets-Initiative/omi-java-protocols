package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * cancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * CanceledByUser
     */
    CANCELED_BY_USER((short) 0),

    /**
     * CanceledBySystem
     */
    CANCELED_BY_SYSTEM((short) 7),

    /**
     * CanceledForReasonabilityLimits
     */
    CANCELED_FOR_REASONABILITY_LIMITS((short) 10),

    /**
     * CanceledAtMarketClose
     */
    CANCELED_AT_MARKET_CLOSE((short) 11),

    /**
     * CanceledForIPL
     */
    CANCELED_FOR_IPL((short) 13),

    /**
     * CanceledForIOC
     */
    CANCELED_FOR_IOC((short) 27),

    /**
     * CanceledForFOK
     */
    CANCELED_FOR_FOK((short) 28),

    /**
     * CanceledForMarket
     */
    CANCELED_FOR_MARKET((short) 31),

    /**
     * cancelReason
     */
    NO_VALUE((short) 255);

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelReason(short wire) {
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
    public static CancelReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
