package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * How the opening or closing price was derived.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Ut
     */
    UT('A', "Ut"),

    /**
     * At
     */
    AT('B', "At"),

    /**
     * Mid Of Bbo
     */
    MID_OF_BBO('C', "Mid Of Bbo"),

    /**
     * Last At
     */
    LAST_AT('D', "Last At"),

    /**
     * Last Ut
     */
    LAST_UT('E', "Last Ut"),

    /**
     * Manual
     */
    MANUAL('F', "Manual"),

    /**
     * Vwap
     */
    VWAP('H', "Vwap"),

    /**
     * Previous Close
     */
    PREVIOUS_CLOSE('I', "Previous Close"),

    /**
     * Zero
     */
    ZERO('J', "Zero"),

    /**
     * Vwap Of N Volume
     */
    VWAP_OF_N_VOLUME('L', "Vwap Of N Volume"),

    /**
     * Best Bid
     */
    BEST_BID('U', "Best Bid"),

    /**
     * Best Offer
     */
    BEST_OFFER('V', "Best Offer"),

    /**
     * Reference Price
     */
    REFERENCE_PRICE('Y', "Reference Price");

    private final char wire;

    private final String description;

    OpenCloseIndicator(char wire, String description) {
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
    public static Optional<OpenCloseIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(UT);
            case 'B' -> Optional.of(AT);
            case 'C' -> Optional.of(MID_OF_BBO);
            case 'D' -> Optional.of(LAST_AT);
            case 'E' -> Optional.of(LAST_UT);
            case 'F' -> Optional.of(MANUAL);
            case 'H' -> Optional.of(VWAP);
            case 'I' -> Optional.of(PREVIOUS_CLOSE);
            case 'J' -> Optional.of(ZERO);
            case 'L' -> Optional.of(VWAP_OF_N_VOLUME);
            case 'U' -> Optional.of(BEST_BID);
            case 'V' -> Optional.of(BEST_OFFER);
            case 'Y' -> Optional.of(REFERENCE_PRICE);
            default -> Optional.empty();
        };
    }
}
