package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums;

/**
 * Flag identifying whether the security is included in the index. '0' securities are included in the ETF but not in the Index; '1' securities are included in the Index.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexConstituent {

    /**
     * Included In Etf Not In Index
     */
    INCLUDED_IN_ETF_NOT_IN_INDEX('0'),

    /**
     * Included In Index
     */
    INCLUDED_IN_INDEX('1');

    private static final IndexConstituent[] BY_WIRE = new IndexConstituent[256];

    static {
        for (IndexConstituent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexConstituent(char wire) {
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
    public static IndexConstituent get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
