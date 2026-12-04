package omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

import java.util.Optional;

/**
 * See Stock Execution Venues
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StockVenue {

    /**
     * Not Applicable (not a stock leg execution)
     */
    NOT_APPLICABLE('X', "Not Applicable (not a stock leg execution)"),

    /**
     * BNY ConvergEx U.S. Transaction Services
     */
    BNY_CONVERG_EX_US_TRANSACTION_SERVICES('A', "BNY ConvergEx U.S. Transaction Services"),

    /**
     * BNY ConvergEx Millennium ATS
     */
    BNY_CONVERG_EX_MILLENNIUM_ATS('B', "BNY ConvergEx Millennium ATS"),

    /**
     * Cheevers
     */
    CHEEVERS('G', "Cheevers"),

    /**
     * Libucki
     */
    LIBUCKI('H', "Libucki"),

    /**
     * FOG Equities
     */
    FOG_EQUITIES('I', "FOG Equities"),

    /**
     * Knight Capital Group (KCG)
     */
    KNIGHT_CAPITAL_GROUP('J', "Knight Capital Group (KCG)");

    private final char wire;

    private final String description;

    StockVenue(char wire, String description) {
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
    public static Optional<StockVenue> fromWire(char wire) {
        return switch (wire) {
            case 'X' -> Optional.of(NOT_APPLICABLE);
            case 'A' -> Optional.of(BNY_CONVERG_EX_US_TRANSACTION_SERVICES);
            case 'B' -> Optional.of(BNY_CONVERG_EX_MILLENNIUM_ATS);
            case 'G' -> Optional.of(CHEEVERS);
            case 'H' -> Optional.of(LIBUCKI);
            case 'I' -> Optional.of(FOG_EQUITIES);
            case 'J' -> Optional.of(KNIGHT_CAPITAL_GROUP);
            default -> Optional.empty();
        };
    }
}
