package omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums;

/**
 * Indicates the IOI type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IoiTransType {

    /**
     * New
     */
    NEW('N'),

    /**
     * Cancel
     */
    CANCEL('C'),

    /**
     * Expire
     */
    EXPIRE('E');

    private static final IoiTransType[] BY_WIRE = new IoiTransType[256];

    static {
        for (IoiTransType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IoiTransType(char wire) {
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
    public static IoiTransType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
