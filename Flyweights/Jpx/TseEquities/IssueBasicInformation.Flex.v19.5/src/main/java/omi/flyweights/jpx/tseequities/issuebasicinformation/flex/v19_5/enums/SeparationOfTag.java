package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Control Code DC3 (0x13) between tags, or DC1 (0x11) on the tag that ends the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeparationOfTag {

    /**
     * DC3, 0x13, another tag follows
     */
    SEPARATION_BETWEEN_TAG((short) 19),

    /**
     * DC1, 0x11, this tag ends the message
     */
    END_OF_MESSAGE((short) 17);

    private static final SeparationOfTag[] BY_WIRE = new SeparationOfTag[256];

    static {
        for (SeparationOfTag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SeparationOfTag(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SeparationOfTag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
