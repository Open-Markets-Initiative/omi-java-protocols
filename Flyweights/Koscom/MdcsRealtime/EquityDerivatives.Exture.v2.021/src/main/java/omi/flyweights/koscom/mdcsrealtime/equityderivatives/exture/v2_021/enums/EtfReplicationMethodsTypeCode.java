package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * ETF's underlying assets replication methods type code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtfReplicationMethodsTypeCode {

    /**
     * Physical Passive
     */
    PHYSICAL_PASSIVE('P'),

    /**
     * Synthetic Passive
     */
    SYNTHETIC_PASSIVE('S'),

    /**
     * Physical Active
     */
    PHYSICAL_ACTIVE('A'),

    /**
     * Synthetic Active
     */
    SYNTHETIC_ACTIVE('T'),

    /**
     * N/A(POF Listed Class)
     */
    POF_LISTED_CLASS('N');

    private static final EtfReplicationMethodsTypeCode[] BY_WIRE = new EtfReplicationMethodsTypeCode[256];

    static {
        for (EtfReplicationMethodsTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EtfReplicationMethodsTypeCode(char wire) {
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
    public static EtfReplicationMethodsTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
