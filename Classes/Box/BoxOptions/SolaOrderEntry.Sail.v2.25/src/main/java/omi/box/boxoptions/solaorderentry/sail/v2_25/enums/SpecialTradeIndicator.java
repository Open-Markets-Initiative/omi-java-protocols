package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialTradeIndicator {

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A', "As Of Trade"),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B', "Block Trade"),

    /**
     * Late Trade
     */
    LATE_TRADE('L', "Late Trade"),

    /**
     * Hidden Trade
     */
    HIDDEN_TRADE('O', "Hidden Trade"),

    /**
     * Size Adjustment Trade
     */
    SIZE_ADJUSTMENT_TRADE('S', "Size Adjustment Trade"),

    /**
     * Floor Trade
     */
    FLOOR_TRADE('R', "Floor Trade"),

    /**
     * Customer Cross Order Or Qualified Contingent Cross Order Applies To Solicitation Facilitation And Floor Trade Only
     */
    CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER_APPLIES_TO_SOLICITATION_FACILITATION_AND_FLOOR_TRADE_ONLY('D', "Customer Cross Order Or Qualified Contingent Cross Order Applies To Solicitation Facilitation And Floor Trade Only"),

    /**
     * Contingent Trade Trade Was Not Controlled Against The Nbbo
     */
    CONTINGENT_TRADE_TRADE_WAS_NOT_CONTROLLED_AGAINST_THE_NBBO('g', "Contingent Trade Trade Was Not Controlled Against The Nbbo");

    private final char wire;

    private final String description;

    SpecialTradeIndicator(char wire, String description) {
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
    public static Optional<SpecialTradeIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AS_OF_TRADE);
            case 'B' -> Optional.of(BLOCK_TRADE);
            case 'L' -> Optional.of(LATE_TRADE);
            case 'O' -> Optional.of(HIDDEN_TRADE);
            case 'S' -> Optional.of(SIZE_ADJUSTMENT_TRADE);
            case 'R' -> Optional.of(FLOOR_TRADE);
            case 'D' -> Optional.of(CUSTOMER_CROSS_ORDER_OR_QUALIFIED_CONTINGENT_CROSS_ORDER_APPLIES_TO_SOLICITATION_FACILITATION_AND_FLOOR_TRADE_ONLY);
            case 'g' -> Optional.of(CONTINGENT_TRADE_TRADE_WAS_NOT_CONTROLLED_AGAINST_THE_NBBO);
            default -> Optional.empty();
        };
    }
}
