package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Gives more information to the user when this is a correction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectionType {

    /**
     * Not Applicable (Used when message is generated due to a transaction other than Trade corrections)
     */
    NOT_APPLICABLE('1', "Not Applicable (Used when message is generated due to a transaction other than Trade corrections)"),

    /**
     * Price Andor Size Change
     */
    PRICE_ANDOR_SIZE_CHANGE('2', "Price Andor Size Change"),

    /**
     * This side Clearing change (Could affect size for Trade splits)
     */
    THIS_SIDE_CLEARING_CHANGE('3', "This side Clearing change (Could affect size for Trade splits)"),

    /**
     * Contra Side Clearing Change
     */
    CONTRA_SIDE_CLEARING_CHANGE('4', "Contra Side Clearing Change"),

    /**
     * Both Side Clearing Change
     */
    BOTH_SIDE_CLEARING_CHANGE('5', "Both Side Clearing Change");

    private final char wire;

    private final String description;

    CorrectionType(char wire, String description) {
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
    public static Optional<CorrectionType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NOT_APPLICABLE);
            case '2' -> Optional.of(PRICE_ANDOR_SIZE_CHANGE);
            case '3' -> Optional.of(THIS_SIDE_CLEARING_CHANGE);
            case '4' -> Optional.of(CONTRA_SIDE_CLEARING_CHANGE);
            case '5' -> Optional.of(BOTH_SIDE_CLEARING_CHANGE);
            default -> Optional.empty();
        };
    }
}
