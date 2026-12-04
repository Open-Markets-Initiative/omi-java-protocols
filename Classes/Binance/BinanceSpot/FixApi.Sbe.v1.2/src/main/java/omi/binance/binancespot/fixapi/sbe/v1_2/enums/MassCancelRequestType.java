package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * MassCancelRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelRequestType {

    /**
     * CancelSymbolOrders
     */
    CANCEL_SYMBOL_ORDERS('1', "CancelSymbolOrders"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable");

    private final char wire;

    private final String description;

    MassCancelRequestType(char wire, String description) {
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
    public static Optional<MassCancelRequestType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CANCEL_SYMBOL_ORDERS);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
