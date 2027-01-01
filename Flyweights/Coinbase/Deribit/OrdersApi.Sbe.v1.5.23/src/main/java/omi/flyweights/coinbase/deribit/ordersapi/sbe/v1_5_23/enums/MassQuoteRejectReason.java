package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassQuoteRejectReason {

    /**
     * SYSTEM_ERROR
     */
    SYSTEM_ERROR((byte) 0),

    /**
     * INVALID_MMP_GROUP
     */
    INVALID_MMP_GROUP((byte) 1),

    /**
     * MMP_GROUP_DISABLED
     */
    MMP_GROUP_DISABLED((byte) 2),

    /**
     * MMP_GROUP_FROZEN
     */
    MMP_GROUP_FROZEN((byte) 3),

    /**
     * TOO_MANY_QUOTES
     */
    TOO_MANY_QUOTES((byte) 4),

    /**
     * INVALID_INSTRUMENT
     */
    INVALID_INSTRUMENT((byte) 5),

    /**
     * gateway rate limit exceeded
     */
    RATE_LIMIT((byte) 6),

    /**
     * Portfolio is locked
     */
    PORTFOLIO_LOCKED((byte) 7),

    /**
     * the same instrument appears in more than one entry of a single mass quote
     */
    DUPLICATE_INSTRUMENT((byte) 8),

    /**
     * MMP minimum freeze duration not yet elapsed
     */
    MMP_MIN_FREEZE_TIME_NOT_ELAPSED((byte) 9),

    /**
     * instrument not in portfolio whitelist
     */
    PORTFOLIO_INSTRUMENT_NOT_ALLOWED((byte) 10);

    private static final MassQuoteRejectReason[] BY_WIRE = new MassQuoteRejectReason[256];

    static {
        for (MassQuoteRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MassQuoteRejectReason(byte wire) {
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
    public static MassQuoteRejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
