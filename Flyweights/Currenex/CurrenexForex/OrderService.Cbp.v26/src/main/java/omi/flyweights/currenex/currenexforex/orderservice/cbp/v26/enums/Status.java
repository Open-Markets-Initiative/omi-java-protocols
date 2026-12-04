package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * P=Replaced,C=Cancelled,R=Rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Rejected
     */
    REJECTED('R'),

    /**
     * Replaced
     */
    REPLACED('P'),

    /**
     * Cancelled
     */
    CANCELLED('C'),

    /**
     * Expired
     */
    EXPIRED('E');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
