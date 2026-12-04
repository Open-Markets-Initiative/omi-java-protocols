package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The Offer Wanted/Bid Wanted Indicator field indicates a special, unpriced OTCBB quotation from a market participant
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WantedIndicator {

    /**
     * Bid
     */
    BID('B', "Bid"),

    /**
     * Not applicable
     */
    NOT_APPLICABLE('N', "Not applicable"),

    /**
     * Offer
     */
    OFFER('O', "Offer"),

    /**
     * Bid and Offer
     */
    BID_AND_OFFER('W', "Bid and Offer");

    private final char wire;

    private final String description;

    WantedIndicator(char wire, String description) {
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
    public static Optional<WantedIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BID);
            case 'N' -> Optional.of(NOT_APPLICABLE);
            case 'O' -> Optional.of(OFFER);
            case 'W' -> Optional.of(BID_AND_OFFER);
            default -> Optional.empty();
        };
    }
}
