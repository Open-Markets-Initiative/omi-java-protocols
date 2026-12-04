package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Option Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionType {

    /**
     * American Standard Option
     */
    AMERICAN_STANDARD_OPTION((short) 0, "American Standard Option"),

    /**
     * American Flex Option Physical Delivery
     */
    AMERICAN_FLEX_OPTION_PHYSICAL_DELIVERY((short) 1, "American Flex Option Physical Delivery"),

    /**
     * European Flex Option Physical Delivery
     */
    EUROPEAN_FLEX_OPTION_PHYSICAL_DELIVERY((short) 2, "European Flex Option Physical Delivery"),

    /**
     * American Flex Option Cash Delivery
     */
    AMERICAN_FLEX_OPTION_CASH_DELIVERY((short) 3, "American Flex Option Cash Delivery"),

    /**
     * European Flex Option Cash Delivery
     */
    EUROPEAN_FLEX_OPTION_CASH_DELIVERY((short) 4, "European Flex Option Cash Delivery");

    private final short wire;

    private final String description;

    OptionType(short wire, String description) {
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
    public static Optional<OptionType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(AMERICAN_STANDARD_OPTION);
            case 1 -> Optional.of(AMERICAN_FLEX_OPTION_PHYSICAL_DELIVERY);
            case 2 -> Optional.of(EUROPEAN_FLEX_OPTION_PHYSICAL_DELIVERY);
            case 3 -> Optional.of(AMERICAN_FLEX_OPTION_CASH_DELIVERY);
            case 4 -> Optional.of(EUROPEAN_FLEX_OPTION_CASH_DELIVERY);
            default -> Optional.empty();
        };
    }
}
