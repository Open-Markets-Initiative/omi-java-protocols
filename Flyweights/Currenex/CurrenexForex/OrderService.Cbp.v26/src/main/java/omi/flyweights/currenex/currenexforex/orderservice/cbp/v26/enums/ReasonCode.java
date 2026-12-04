package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * Reason Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReasonCode {

    /**
     * Not Resendable
     */
    NOT_RESENDABLE('1'),

    /**
     * Not Available
     */
    NOT_AVAILABLE('2');

    private static final ReasonCode[] BY_WIRE = new ReasonCode[256];

    static {
        for (ReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReasonCode(char wire) {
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
    public static ReasonCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
