package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.enums;

/**
 * Regular or Sub-Rm securities
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingType {

    /**
     * Regular Securities
     */
    REGULAR_SECURITIES('R'),

    /**
     * Sub Rm Securities
     */
    SUB_RM_SECURITIES('S');

    private static final ListingType[] BY_WIRE = new ListingType[256];

    static {
        for (ListingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListingType(char wire) {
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
    public static ListingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
