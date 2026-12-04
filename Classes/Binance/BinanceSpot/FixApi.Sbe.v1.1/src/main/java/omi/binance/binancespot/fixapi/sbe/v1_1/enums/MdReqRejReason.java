package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * MDReqRejReason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdReqRejReason {

    /**
     * DuplicateMdReqID
     */
    DUPLICATE_MD_REQ_ID('1', "DuplicateMdReqID"),

    /**
     * TooManySubscriptions
     */
    TOO_MANY_SUBSCRIPTIONS('2', "TooManySubscriptions"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * MDReqRejReason
     */
    NO_VALUE('0', "MDReqRejReason");

    private final char wire;

    private final String description;

    MdReqRejReason(char wire, String description) {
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
    public static Optional<MdReqRejReason> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(DUPLICATE_MD_REQ_ID);
            case '2' -> Optional.of(TOO_MANY_SUBSCRIPTIONS);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
