package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * Y/N to whether a current page is filled with only ISINs.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsinOnACurrentPage {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final IsinOnACurrentPage[] BY_WIRE = new IsinOnACurrentPage[256];

    static {
        for (IsinOnACurrentPage value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsinOnACurrentPage(char wire) {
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
    public static IsinOnACurrentPage get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
