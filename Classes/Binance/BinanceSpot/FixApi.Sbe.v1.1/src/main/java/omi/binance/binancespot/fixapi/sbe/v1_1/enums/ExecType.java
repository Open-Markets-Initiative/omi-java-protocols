package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * ExecType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New
     */
    NEW('0', "New"),

    /**
     * Canceled
     */
    CANCELED('4', "Canceled"),

    /**
     * Replaced
     */
    REPLACED('5', "Replaced"),

    /**
     * Rejected
     */
    REJECTED('8', "Rejected"),

    /**
     * Trade
     */
    TRADE('F', "Trade"),

    /**
     * Expired
     */
    EXPIRED('C', "Expired"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable");

    private final char wire;

    private final String description;

    ExecType(char wire, String description) {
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
    public static Optional<ExecType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW);
            case '4' -> Optional.of(CANCELED);
            case '5' -> Optional.of(REPLACED);
            case '8' -> Optional.of(REJECTED);
            case 'F' -> Optional.of(TRADE);
            case 'C' -> Optional.of(EXPIRED);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
