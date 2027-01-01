package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * reason
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRejectReason {

    /**
     * ERROR
     */
    ERROR((byte) 0),

    /**
     * INVALID_MMP_GROUP
     */
    INVALID_MMP_GROUP((byte) 1),

    /**
     * CLIENT_PERMISSION_ERROR
     */
    CLIENT_PERMISSION_ERROR((byte) 2),

    /**
     * NOT_ALLOWED_BY_MARKET_STATE
     */
    NOT_ALLOWED_BY_MARKET_STATE((byte) 3);

    private static final MassCancelRejectReason[] BY_WIRE = new MassCancelRejectReason[256];

    static {
        for (MassCancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MassCancelRejectReason(byte wire) {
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
    public static MassCancelRejectReason get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
