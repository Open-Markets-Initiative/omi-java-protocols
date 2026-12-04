package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

/**
 * Encryption method, 0 if unencrypted.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EncryptMethod {

    /**
     * Unencrypted
     */
    UNENCRYPTED((short) 0);

    private static final EncryptMethod[] BY_WIRE = new EncryptMethod[256];

    static {
        for (EncryptMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EncryptMethod(short wire) {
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
    public static EncryptMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
