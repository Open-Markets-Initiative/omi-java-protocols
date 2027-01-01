package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * Indicates the message is a bulletin.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BulletinIndicator {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * Default
     */
    NO('N');

    private static final BulletinIndicator[] BY_WIRE = new BulletinIndicator[256];

    static {
        for (BulletinIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BulletinIndicator(char wire) {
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
    public static BulletinIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
