package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * rfcStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfcStatus {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Success
     */
    SUCCESS((short) 1),

    /**
     * PartialSuccessBidFailure
     */
    PARTIAL_SUCCESS_BID_FAILURE((short) 2),

    /**
     * PartialSuccessOfferFailure
     */
    PARTIAL_SUCCESS_OFFER_FAILURE((short) 3),

    /**
     * Failure
     */
    FAILURE((short) 4);

    private static final RfcStatus[] BY_WIRE = new RfcStatus[256];

    static {
        for (RfcStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfcStatus(short wire) {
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
    public static RfcStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
