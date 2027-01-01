package omi.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

import java.util.Optional;

/**
 * Ask/Bid Type Code 1: ASK 2: BID 3: BID + ASK
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AskBidTypeCode {

    /**
     * Ask
     */
    ASK('1', "Ask"),

    /**
     * Bid
     */
    BID('2', "Bid"),

    /**
     * BID + ASK
     */
    BID_AND_ASK('3', "BID + ASK"),

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A");

    private final char wire;

    private final String description;

    AskBidTypeCode(char wire, String description) {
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
    public static Optional<AskBidTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ASK);
            case '2' -> Optional.of(BID);
            case '3' -> Optional.of(BID_AND_ASK);
            case '0' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
