package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondSaleTypeCode {

    /**
     * Pre Issue Sale
     */
    PRE_ISSUE_SALE('1'),

    /**
     * Issue Sale
     */
    ISSUE_SALE('2'),

    /**
     * Post Issue Sale
     */
    POST_ISSUE_SALE('3'),

    /**
     * Bond Sale Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final BondSaleTypeCode[] BY_WIRE = new BondSaleTypeCode[256];

    static {
        for (BondSaleTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BondSaleTypeCode(char wire) {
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
    public static BondSaleTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
