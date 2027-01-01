package omi.euronext.optiq.marketdatagateway.sbe.v5_19.enums;

import java.util.Optional;

/**
 * indexPriceCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexPriceCode {

    /**
     * Only_Index
     */
    ONLY_INDEX((short) 0, "Only_Index"),

    /**
     * Index_and_Session_High
     */
    INDEX_AND_SESSION_HIGH((short) 1, "Index_and_Session_High"),

    /**
     * Index_and_Session_Low
     */
    INDEX_AND_SESSION_LOW((short) 2, "Index_and_Session_Low"),

    /**
     * Index_and_Session_High_and_Low__typically_first_price_
     */
    INDEX_AND_SESSION_HIGH_AND_LOW_TYPICALLY_FIRST_PRICE((short) 3, "Index_and_Session_High_and_Low__typically_first_price_"),

    /**
     * Only_Session_High
     */
    ONLY_SESSION_HIGH((short) 4, "Only_Session_High"),

    /**
     * Only_Session_Low
     */
    ONLY_SESSION_LOW((short) 5, "Only_Session_Low"),

    /**
     * Previous_Day_Close
     */
    PREVIOUS_DAY_CLOSE((short) 6, "Previous_Day_Close");

    private final short wire;

    private final String description;

    IndexPriceCode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<IndexPriceCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(ONLY_INDEX);
            case 1 -> Optional.of(INDEX_AND_SESSION_HIGH);
            case 2 -> Optional.of(INDEX_AND_SESSION_LOW);
            case 3 -> Optional.of(INDEX_AND_SESSION_HIGH_AND_LOW_TYPICALLY_FIRST_PRICE);
            case 4 -> Optional.of(ONLY_SESSION_HIGH);
            case 5 -> Optional.of(ONLY_SESSION_LOW);
            case 6 -> Optional.of(PREVIOUS_DAY_CLOSE);
            default -> Optional.empty();
        };
    }
}
