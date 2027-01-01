package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingTypeCode {

    /**
     * New Listing
     */
    NEW_LISTING('1'),

    /**
     * Additional Listing
     */
    ADDITIONAL_LISTING('2'),

    /**
     * Existing Issue
     */
    EXISTING_ISSUE('3'),

    /**
     * Initial Listing
     */
    INITIAL_LISTING('4'),

    /**
     * Adjusted Issue
     */
    ADJUSTED_ISSUE('5'),

    /**
     * Special Case
     */
    SPECIAL_CASE('6');

    private static final ListingTypeCode[] BY_WIRE = new ListingTypeCode[256];

    static {
        for (ListingTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListingTypeCode(char wire) {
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
    public static ListingTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
