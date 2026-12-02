package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Client-generated enter order request.
     */
    ENTER_ORDER('O'),

    /**
     * Client-generated enter market maker order request.
     */
    ENTER_MM_ORDER('P'),

    /**
     * Client-generated replace order request.
     */
    REPLACE_ORDER('U'),

    /**
     * Client-generated cancel order request.
     */
    CANCEL_ORDER('X'),

    /**
     * Client-generated request to cancel an order by system-assigned order ID.
     */
    CANCEL_BY_ORDER_ID('Y'),

    /**
     * Client-generated request to cancel multiple orders.
     */
    MASS_CANCEL('M');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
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
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
