package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums;

/**
 * 1 = Regular text bulletin, 2 = Special text bulletin
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BulletinType {

    /**
     * Regular Text Bulletin
     */
    REGULAR_TEXT_BULLETIN('1'),

    /**
     * Special Text Bulletin
     */
    SPECIAL_TEXT_BULLETIN('2');

    private static final BulletinType[] BY_WIRE = new BulletinType[256];

    static {
        for (BulletinType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BulletinType(char wire) {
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
    public static BulletinType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
