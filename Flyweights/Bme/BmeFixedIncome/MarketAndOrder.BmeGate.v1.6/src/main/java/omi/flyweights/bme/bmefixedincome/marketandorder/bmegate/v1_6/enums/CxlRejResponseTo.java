package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Type of message responded to
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CxlRejResponseTo {

    /**
     * Simple Order Modification
     */
    SIMPLE_ORDER_MODIFICATION('1'),

    /**
     * Order Cancellation Request
     */
    ORDER_CANCELLATION_REQUEST('2');

    private static final CxlRejResponseTo[] BY_WIRE = new CxlRejResponseTo[256];

    static {
        for (CxlRejResponseTo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CxlRejResponseTo(char wire) {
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
    public static CxlRejResponseTo get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
