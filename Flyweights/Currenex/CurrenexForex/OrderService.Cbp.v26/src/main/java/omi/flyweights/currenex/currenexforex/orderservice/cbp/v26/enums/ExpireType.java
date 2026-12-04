package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums;

/**
 * Expire Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpireType {

    /**
     * Gtc
     */
    GTC('G'),

    /**
     * Ioc
     */
    IOC('I');

    private static final ExpireType[] BY_WIRE = new ExpireType[256];

    static {
        for (ExpireType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpireType(char wire) {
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
    public static ExpireType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
