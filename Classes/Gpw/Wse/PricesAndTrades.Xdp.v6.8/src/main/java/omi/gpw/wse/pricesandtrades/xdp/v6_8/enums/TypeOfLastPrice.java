package omi.gpw.wse.pricesandtrades.xdp.v6_8.enums;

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
     * N Th Traded Price Resume After Unhalting Of The Instrument
     */
    N_TH_TRADED_PRICE_RESUME_AFTER_UNHALTING_OF_THE_INSTRUMENT(7, "N Th Traded Price Resume After Unhalting Of The Instrument");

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
            case 7 -> Optional.of(N_TH_TRADED_PRICE_RESUME_AFTER_UNHALTING_OF_THE_INSTRUMENT);
            default -> Optional.empty();
        };
    }
}
