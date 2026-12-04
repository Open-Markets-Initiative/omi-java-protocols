package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Replay status (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplayResponseStatus {

    /**
     * Accepted Request
     */
    ACCEPTED_REQUEST('A'),

    /**
     * Invalid Market Data Group
     */
    INVALID_MARKET_DATA_GROUP('B'),

    /**
     * Unavailable Service
     */
    UNAVAILABLE_SERVICE('D'),

    /**
     * Not Logged In
     */
    NOT_LOGGED_IN('E'),

    /**
     * Surpass Requests Limit
     */
    SURPASS_REQUESTS_LIMIT('F'),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('G'),

    /**
     * First Invalid Message
     */
    FIRST_INVALID_MESSAGE('J'),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY('K');

    private static final ReplayResponseStatus[] BY_WIRE = new ReplayResponseStatus[256];

    static {
        for (ReplayResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReplayResponseStatus(char wire) {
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
    public static ReplayResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
