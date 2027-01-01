package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Side requesting the trade modification
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RequestedBy {

    /**
     * The buy side is requesting
     */
    BUY('1'),

    /**
     * The sell side is requesting
     */
    SELL('2'),

    /**
     * A branch or corporate manager of either side, or both parties, are requesting
     */
    BOTH('3');

    private static final RequestedBy[] BY_WIRE = new RequestedBy[256];

    static {
        for (RequestedBy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RequestedBy(char wire) {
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
    public static RequestedBy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
