package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Protection Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionType {

    /**
     * Block all MPIDs for this MPID Group ID
     */
    BLOCK('B'),

    /**
     * Block all MPIDs for this MPID Group ID and also mass-cancel all day orders for MPIDs in the group
     */
    BLOCK_AND_MASS_CANCEL('M'),

    /**
     * Warning Only
     */
    WARNING_ONLY('W'),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ProtectionType[] BY_WIRE = new ProtectionType[256];

    static {
        for (ProtectionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProtectionType(char wire) {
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
    public static ProtectionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
