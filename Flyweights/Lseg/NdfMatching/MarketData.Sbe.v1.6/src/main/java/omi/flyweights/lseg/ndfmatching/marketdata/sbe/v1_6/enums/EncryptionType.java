package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * EncryptionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EncryptionType {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * AES128
     */
    AES_128((short) 1);

    private static final EncryptionType[] BY_WIRE = new EncryptionType[256];

    static {
        for (EncryptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EncryptionType(short wire) {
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
    public static EncryptionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
