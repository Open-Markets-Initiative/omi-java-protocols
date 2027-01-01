package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Whether good till cancelled and good till date orders are to be downloaded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RequestForOpenOrders {

    /**
     * Download Gtc And Gtd Orders
     */
    DOWNLOAD_GTC_AND_GTD_ORDERS('G'),

    /**
     * No Open Orders
     */
    NO_OPEN_ORDERS('N');

    private static final RequestForOpenOrders[] BY_WIRE = new RequestForOpenOrders[256];

    static {
        for (RequestForOpenOrders value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RequestForOpenOrders(char wire) {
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
    public static RequestForOpenOrders get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
