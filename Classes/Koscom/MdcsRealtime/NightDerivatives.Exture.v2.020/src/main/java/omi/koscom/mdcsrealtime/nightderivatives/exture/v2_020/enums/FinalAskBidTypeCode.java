package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.enums;

import java.util.Optional;

/**
 * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinalAskBidTypeCode {

    /**
     * Order filled with single price.
     */
    SINGLE_PRICE(' ', "Order filled with single price."),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0', "Not Applicable"),

    /**
     * Ask
     */
    ASK('1', "Ask"),

    /**
     * Bid
     */
    BID('2', "Bid");

    private final char wire;

    private final String description;

    FinalAskBidTypeCode(char wire, String description) {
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
    public static Optional<FinalAskBidTypeCode> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SINGLE_PRICE);
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(ASK);
            case '2' -> Optional.of(BID);
            default -> Optional.empty();
        };
    }
}
