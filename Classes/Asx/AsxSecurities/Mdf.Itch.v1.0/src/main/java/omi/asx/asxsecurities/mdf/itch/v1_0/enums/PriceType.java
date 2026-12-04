package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Type of price published.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceType {

    /**
     * Externally Injected
     */
    EXTERNALLY_INJECTED((short) 0, "Externally Injected"),

    /**
     * Previous Last Paid Price
     */
    PREVIOUS_LAST_PAID_PRICE((short) 3, "Previous Last Paid Price"),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE((short) 4, "Settlement Price"),

    /**
     * Ever last price
     */
    EVER_LAST_PRICE((short) 5, "Ever last price");

    private final short wire;

    private final String description;

    PriceType(short wire, String description) {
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
    public static Optional<PriceType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EXTERNALLY_INJECTED);
            case 3 -> Optional.of(PREVIOUS_LAST_PAID_PRICE);
            case 4 -> Optional.of(SETTLEMENT_PRICE);
            case 5 -> Optional.of(EVER_LAST_PRICE);
            default -> Optional.empty();
        };
    }
}
