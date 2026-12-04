package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Competitive bidding declaration category
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Bidtranstype {

    /**
     * Competitive bidding reservation
     */
    COMPETITIVE_BIDDING_RESERVATION((short) 1, "Competitive bidding reservation"),

    /**
     * Competitive bidding declaration
     */
    COMPETITIVE_BIDDING_DECLARATION((short) 2, "Competitive bidding declaration"),

    /**
     * Response price declaration for a single winning entity
     */
    RESPONSE_PRICE_DECLARATION_FOR_A_SINGLE_WINNING_ENTITY((short) 3, "Response price declaration for a single winning entity");

    private final short wire;

    private final String description;

    Bidtranstype(short wire, String description) {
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
    public static Optional<Bidtranstype> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(COMPETITIVE_BIDDING_RESERVATION);
            case 2 -> Optional.of(COMPETITIVE_BIDDING_DECLARATION);
            case 3 -> Optional.of(RESPONSE_PRICE_DECLARATION_FOR_A_SINGLE_WINNING_ENTITY);
            default -> Optional.empty();
        };
    }
}
