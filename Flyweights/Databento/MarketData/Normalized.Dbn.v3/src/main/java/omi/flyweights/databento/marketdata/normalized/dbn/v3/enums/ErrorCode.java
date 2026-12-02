package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * The error code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorCode {

    /**
     * Auth Failed
     */
    AUTH_FAILED((short) 1),

    /**
     * Api Key Deactivated
     */
    API_KEY_DEACTIVATED((short) 2),

    /**
     * Connection Limit Exceeded
     */
    CONNECTION_LIMIT_EXCEEDED((short) 3),

    /**
     * Symbol Resolution Failed
     */
    SYMBOL_RESOLUTION_FAILED((short) 4),

    /**
     * Invalid Subscription
     */
    INVALID_SUBSCRIPTION((short) 5),

    /**
     * Internal Error
     */
    INTERNAL_ERROR((short) 6),

    /**
     * Skipped Records After Slow Reading
     */
    SKIPPED_RECORDS_AFTER_SLOW_READING((short) 7),

    /**
     * Replay Data Aged Out
     */
    REPLAY_DATA_AGED_OUT((short) 8),

    /**
     * Unset
     */
    UNSET((short) 255);

    private static final ErrorCode[] BY_WIRE = new ErrorCode[256];

    static {
        for (ErrorCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ErrorCode(short wire) {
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
    public static ErrorCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
