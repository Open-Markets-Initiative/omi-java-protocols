package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * Status of the recovery request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RecoveryStatus {

    /**
     * Request Accepted
     */
    REQUEST_ACCEPTED('A'),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('O'),

    /**
     * Invalid Group Or Instrument
     */
    INVALID_GROUP_OR_INSTRUMENT('a'),

    /**
     * Request Limit Reached
     */
    REQUEST_LIMIT_REACHED('b'),

    /**
     * Concurrent Limit Reached
     */
    CONCURRENT_LIMIT_REACHED('c'),

    /**
     * Invalid Recovery Type Or Request Level
     */
    INVALID_RECOVERY_TYPE_OR_REQUEST_LEVEL('d'),

    /**
     * Failed Other
     */
    FAILED_OTHER('e');

    private static final RecoveryStatus[] BY_WIRE = new RecoveryStatus[256];

    static {
        for (RecoveryStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RecoveryStatus(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RecoveryStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
