package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Pre-Issue Sae ,2: Issue Sale, 3: Post-Issue Sale
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BondSaleTypeCode {

    /**
     * Pre Issue Sale
     */
    PRE_ISSUE_SALE('1', "Pre Issue Sale"),

    /**
     * Issue Sale
     */
    ISSUE_SALE('2', "Issue Sale"),

    /**
     * Post Issue Sale
     */
    POST_ISSUE_SALE('3', "Post Issue Sale"),

    /**
     * Bond Sale Type Code null sentinel
     */
    NO_VALUE(' ', "Bond Sale Type Code null sentinel");

    private final char wire;

    private final String description;

    BondSaleTypeCode(char wire, String description) {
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
    public static Optional<BondSaleTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(PRE_ISSUE_SALE);
            case '2' -> Optional.of(ISSUE_SALE);
            case '3' -> Optional.of(POST_ISSUE_SALE);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
