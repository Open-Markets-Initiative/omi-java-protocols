package omi.gpw.bondspot.bonds.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * This message informs about the accrued interest for bonds and mortgage- backed bonds
     */
    ACCRUED_INTEREST_MESSAGE(601, "This message informs about the accrued interest for bonds and mortgage- backed bonds"),

    /**
     * This message informs about the interest for settlement day for bonds and mortgage-backed bonds
     */
    INTEREST_FOR_SETTLEMENT_DAY_MESSAGE(602, "This message informs about the interest for settlement day for bonds and mortgage-backed bonds"),

    /**
     * This message informs about the values of particular types of yield to maturity (YTM)
     */
    YIELD_TO_MATURITY_MESSAGE(603, "This message informs about the values of particular types of yield to maturity (YTM)");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 601 -> Optional.of(ACCRUED_INTEREST_MESSAGE);
            case 602 -> Optional.of(INTEREST_FOR_SETTLEMENT_DAY_MESSAGE);
            case 603 -> Optional.of(YIELD_TO_MATURITY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
