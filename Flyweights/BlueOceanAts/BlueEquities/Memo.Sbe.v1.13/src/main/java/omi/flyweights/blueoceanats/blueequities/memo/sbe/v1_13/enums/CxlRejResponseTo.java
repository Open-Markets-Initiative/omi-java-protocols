package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Identifies the request type the cancel reject was issued for
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CxlRejResponseTo {

    /**
     * OrderCancelRequest
     */
    ORDER_CANCEL_REQUEST('1'),

    /**
     * OrderCancelReplaceRequest
     */
    ORDER_CANCEL_REPLACE_REQUEST('2');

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
