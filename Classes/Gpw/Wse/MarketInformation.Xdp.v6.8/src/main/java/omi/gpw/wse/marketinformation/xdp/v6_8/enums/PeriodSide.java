package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates the side for an instrument beginning or ending a Bid only or Offer only situation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodSide {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0', "Not Applicable"),

    /**
     * Bid Only
     */
    BID_ONLY('1', "Bid Only"),

    /**
     * Offer Only
     */
    OFFER_ONLY('2', "Offer Only");

    private final char wire;

    private final String description;

    PeriodSide(char wire, String description) {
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
    public static Optional<PeriodSide> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(BID_ONLY);
            case '2' -> Optional.of(OFFER_ONLY);
            default -> Optional.empty();
        };
    }
}
