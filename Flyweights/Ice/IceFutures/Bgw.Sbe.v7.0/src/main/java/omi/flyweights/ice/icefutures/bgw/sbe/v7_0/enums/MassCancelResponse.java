package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * massCancelResponse
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelResponse {

    /**
     * Rejected
     */
    REJECTED((short) 0),

    /**
     * CancelForTradingSession
     */
    CANCEL_FOR_TRADING_SESSION((short) 6),

    /**
     * CancelAllForTrader
     */
    CANCEL_ALL_FOR_TRADER((short) 10);

    private static final MassCancelResponse[] BY_WIRE = new MassCancelResponse[256];

    static {
        for (MassCancelResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelResponse(short wire) {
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
    public static MassCancelResponse get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
