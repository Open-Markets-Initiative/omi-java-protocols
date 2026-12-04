package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Request type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IoiQltyInd {

    /**
     * High Rfq Requested
     */
    HIGH_RFQ_REQUESTED('H'),

    /**
     * Medium Order Requested
     */
    MEDIUM_ORDER_REQUESTED('M');

    private static final IoiQltyInd[] BY_WIRE = new IoiQltyInd[256];

    static {
        for (IoiQltyInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IoiQltyInd(char wire) {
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
    public static IoiQltyInd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
