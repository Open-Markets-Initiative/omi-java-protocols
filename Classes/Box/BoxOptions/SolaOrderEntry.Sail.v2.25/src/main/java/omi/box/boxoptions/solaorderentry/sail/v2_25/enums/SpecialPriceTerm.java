package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialPriceTerm {

    /**
     * Solicitation Auction
     */
    SOLICITATION_AUCTION('B', "Solicitation Auction"),

    /**
     * Facilitation Auction
     */
    FACILITATION_AUCTION('C', "Facilitation Auction"),

    /**
     * Regular Pip
     */
    REGULAR_PIP('G', "Regular Pip"),

    /**
     * Customer Cross Order Or Qualified Contingent Cross Order
     */
    CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER('X', "Customer Cross Order Or Qualified Contingent Cross Order"),

    /**
     * Directed Order
     */
    DIRECTED_ORDER('O', "Directed Order"),

    /**
     * Preferenced Order
     */
    PREFERENCED_ORDER('P', "Preferenced Order"),

    /**
     * Floor Trade
     */
    FLOOR_TRADE('R', "Floor Trade"),

    /**
     * Indication Of Interest
     */
    INDICATION_OF_INTEREST('A', "Indication Of Interest");

    private final char wire;

    private final String description;

    SpecialPriceTerm(char wire, String description) {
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
    public static Optional<SpecialPriceTerm> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(SOLICITATION_AUCTION);
            case 'C' -> Optional.of(FACILITATION_AUCTION);
            case 'G' -> Optional.of(REGULAR_PIP);
            case 'X' -> Optional.of(CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER);
            case 'O' -> Optional.of(DIRECTED_ORDER);
            case 'P' -> Optional.of(PREFERENCED_ORDER);
            case 'R' -> Optional.of(FLOOR_TRADE);
            case 'A' -> Optional.of(INDICATION_OF_INTEREST);
            default -> Optional.empty();
        };
    }
}
