package omi.siac.cqs.input.cta.v2_10_b.enums;

import java.util.Optional;

/**
 * Identifies the type of Odd Lot Quote appendage on a Partial Reject Message (Short, Long, or Extended)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OddLotQuoteAppendageType {

    /**
     * Odd Lot Quote Short Appendage
     */
    ODD_LOT_QUOTE_SHORT_APPENDAGE('S', "Odd Lot Quote Short Appendage"),

    /**
     * Odd Lot Quote Long Appendage
     */
    ODD_LOT_QUOTE_LONG_APPENDAGE('L', "Odd Lot Quote Long Appendage"),

    /**
     * Odd Lot Quote Extended Appendage
     */
    ODD_LOT_QUOTE_EXTENDED_APPENDAGE('E', "Odd Lot Quote Extended Appendage");

    private final char wire;

    private final String description;

    OddLotQuoteAppendageType(char wire, String description) {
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
    public static Optional<OddLotQuoteAppendageType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(ODD_LOT_QUOTE_SHORT_APPENDAGE);
            case 'L' -> Optional.of(ODD_LOT_QUOTE_LONG_APPENDAGE);
            case 'E' -> Optional.of(ODD_LOT_QUOTE_EXTENDED_APPENDAGE);
            default -> Optional.empty();
        };
    }
}
