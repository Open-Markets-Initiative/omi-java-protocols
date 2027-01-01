package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Listing type code D:Delisted E: Others I: Pre-Issue N: Not Listed Y:Listed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondListingTypeCode {

    /**
     * Delisted
     */
    DELISTED('D', "Delisted"),

    /**
     * Others
     */
    OTHERS('E', "Others"),

    /**
     * Pre Issue
     */
    PRE_ISSUE('I', "Pre Issue"),

    /**
     * Not Listed
     */
    NOT_LISTED('N', "Not Listed"),

    /**
     * Listed
     */
    LISTED('Y', "Listed");

    private final char wire;

    private final String description;

    BondListingTypeCode(char wire, String description) {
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
    public static Optional<BondListingTypeCode> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(DELISTED);
            case 'E' -> Optional.of(OTHERS);
            case 'I' -> Optional.of(PRE_ISSUE);
            case 'N' -> Optional.of(NOT_LISTED);
            case 'Y' -> Optional.of(LISTED);
            default -> Optional.empty();
        };
    }
}
