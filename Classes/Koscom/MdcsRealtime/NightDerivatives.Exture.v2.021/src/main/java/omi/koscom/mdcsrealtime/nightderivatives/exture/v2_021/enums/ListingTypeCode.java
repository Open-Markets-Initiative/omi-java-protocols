package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: New listing 2: Additional Listing 3: Existing Issue 4: Initial Listing 5: Adjusted Issue 6: Special Case.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListingTypeCode {

    /**
     * New Listing
     */
    NEW_LISTING('1', "New Listing"),

    /**
     * Additional Listing
     */
    ADDITIONAL_LISTING('2', "Additional Listing"),

    /**
     * Existing Issue
     */
    EXISTING_ISSUE('3', "Existing Issue"),

    /**
     * Initial Listing
     */
    INITIAL_LISTING('4', "Initial Listing"),

    /**
     * Adjusted Issue
     */
    ADJUSTED_ISSUE('5', "Adjusted Issue"),

    /**
     * Special Case
     */
    SPECIAL_CASE('6', "Special Case");

    private final char wire;

    private final String description;

    ListingTypeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ListingTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NEW_LISTING);
            case '2' -> Optional.of(ADDITIONAL_LISTING);
            case '3' -> Optional.of(EXISTING_ISSUE);
            case '4' -> Optional.of(INITIAL_LISTING);
            case '5' -> Optional.of(ADJUSTED_ISSUE);
            case '6' -> Optional.of(SPECIAL_CASE);
            default -> Optional.empty();
        };
    }
}
