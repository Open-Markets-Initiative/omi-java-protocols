package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums;

/**
 * requestTradingLock
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RequestTradingLock {

    /**
     * FALSE
     */
    FALSE((byte) 0),

    /**
     * TRUE
     */
    TRUE((byte) 1);

    private static final RequestTradingLock[] BY_WIRE = new RequestTradingLock[256];

    static {
        for (RequestTradingLock value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RequestTradingLock(byte wire) {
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
    public static RequestTradingLock get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
