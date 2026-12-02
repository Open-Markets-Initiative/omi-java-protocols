package omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums;

/**
 * Reply Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplyType {

    /**
     * Accepted
     */
    ACCEPTED('1'),

    /**
     * Rejected
     */
    REJECTED('2');

    private static final ReplyType[] BY_WIRE = new ReplyType[256];

    static {
        for (ReplyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReplyType(char wire) {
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
    public static ReplyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
