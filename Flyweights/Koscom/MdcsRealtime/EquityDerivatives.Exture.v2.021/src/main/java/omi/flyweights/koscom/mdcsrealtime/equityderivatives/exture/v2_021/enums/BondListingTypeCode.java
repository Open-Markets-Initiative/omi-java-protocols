package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondListingTypeCode {

    /**
     * Delisted
     */
    DELISTED('D'),

    /**
     * Others
     */
    OTHERS('E'),

    /**
     * Pre Issue
     */
    PRE_ISSUE('I'),

    /**
     * Not Listed
     */
    NOT_LISTED('N'),

    /**
     * Listed
     */
    LISTED('Y');

    private static final BondListingTypeCode[] BY_WIRE = new BondListingTypeCode[256];

    static {
        for (BondListingTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BondListingTypeCode(char wire) {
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
    public static BondListingTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
