package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * New Order acknowledge type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AckStatus {

    /**
     * Rejected
     */
    REJECTED('R'),

    /**
     * Confirmed
     */
    CONFIRMED('C');

    private static final AckStatus[] BY_WIRE = new AckStatus[256];

    static {
        for (AckStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AckStatus(char wire) {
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
    public static AckStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
