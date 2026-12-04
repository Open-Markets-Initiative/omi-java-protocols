package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * RejectCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectCode {

    /**
     * SessionBlocked
     */
    SESSION_BLOCKED('B'),

    /**
     * Credentials
     */
    CREDENTIALS('C'),

    /**
     * DuplicateId
     */
    DUPLICATE_ID('D'),

    /**
     * AlreadyEstablished
     */
    ALREADY_ESTABLISHED('E'),

    /**
     * FlowTypeNotSupported
     */
    FLOW_TYPE_NOT_SUPPORTED('F'),

    /**
     * KeepaliveInterval
     */
    KEEPALIVE_INTERVAL('K'),

    /**
     * Unnegotiated
     */
    UNNEGOTIATED('N'),

    /**
     * Unspecified
     */
    UNSPECIFIED('U');

    private static final RejectCode[] BY_WIRE = new RejectCode[256];

    static {
        for (RejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectCode(char wire) {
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
    public static RejectCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
