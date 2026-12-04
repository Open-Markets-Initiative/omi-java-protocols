package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Indicates the message trade type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfLastPrice {

    /**
     * First Traded Price
     */
    FIRST_TRADED_PRICE(4, "First Traded Price"),

    /**
     * N Traded Price Resume After Reservation
     */
    N_TRADED_PRICE_RESUME_AFTER_RESERVATION(7, "N Traded Price Resume After Reservation");

    private final int wire;

    private final String description;

    TypeOfLastPrice(int wire, String description) {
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
    public static Optional<TypeOfLastPrice> fromWire(int wire) {
        return switch (wire) {
            case 4 -> Optional.of(FIRST_TRADED_PRICE);
            case 7 -> Optional.of(N_TRADED_PRICE_RESUME_AFTER_RESERVATION);
            default -> Optional.empty();
        };
    }
}
