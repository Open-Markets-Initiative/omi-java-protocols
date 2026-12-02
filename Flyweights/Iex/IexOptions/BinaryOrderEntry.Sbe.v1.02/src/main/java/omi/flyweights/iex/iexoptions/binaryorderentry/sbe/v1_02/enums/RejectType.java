package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * rejectType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RejectType {

    /**
     * NewOrderReject
     */
    NEW_ORDER_REJECT((byte) 0),

    /**
     * CancelReplaceRequestReject
     */
    CANCEL_REPLACE_REQUEST_REJECT((byte) 1),

    /**
     * CancelRequestReject
     */
    CANCEL_REQUEST_REJECT((byte) 2),

    /**
     * MassCancelRequestReject
     */
    MASS_CANCEL_REQUEST_REJECT((byte) 3),

    /**
     * NewBulkQuoteReject
     */
    NEW_BULK_QUOTE_REJECT((byte) 4),

    /**
     * RiskLimitUpdateRequestReject
     */
    RISK_LIMIT_UPDATE_REQUEST_REJECT((byte) 5),

    /**
     * RiskActionRequestReject
     */
    RISK_ACTION_REQUEST_REJECT((byte) 6),

    /**
     * PurgeRequestReject
     */
    PURGE_REQUEST_REJECT((byte) 7),

    /**
     * NewIocQuoteReject
     */
    NEW_IOC_QUOTE_REJECT((byte) 8);

    private static final RejectType[] BY_WIRE = new RejectType[256];

    static {
        for (RejectType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RejectType(byte wire) {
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
    public static RejectType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
