package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * massCancelRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Unsupported
     */
    UNSUPPORTED((short) 0),

    /**
     * InvalidTradingSession
     */
    INVALID_TRADING_SESSION((short) 6),

    /**
     * InvalidMarket
     */
    INVALID_MARKET((short) 7),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * massCancelRejectReason
     */
    NO_VALUE((short) 255);

    private static final MassCancelRejectReason[] BY_WIRE = new MassCancelRejectReason[256];

    static {
        for (MassCancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelRejectReason(short wire) {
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
    public static MassCancelRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
