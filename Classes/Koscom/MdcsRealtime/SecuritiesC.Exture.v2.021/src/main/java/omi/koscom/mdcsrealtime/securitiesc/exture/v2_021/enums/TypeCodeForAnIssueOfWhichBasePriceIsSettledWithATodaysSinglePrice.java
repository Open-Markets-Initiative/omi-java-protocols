package omi.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

import java.util.Optional;

/**
 * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice {

    /**
     * Yes
     */
    YES('Y', "Yes"),

    /**
     * No
     */
    NO('N', "No");

    private final char wire;

    private final String description;

    TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice(char wire, String description) {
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
    public static Optional<TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
