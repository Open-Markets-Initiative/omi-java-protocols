package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * This indicator indicates the side phase for an instrument being in a Bid only situation or Offer only situation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodSide {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0', "Not Applicable"),

    /**
     * Bid Only Period
     */
    BID_ONLY_PERIOD('A', "Bid Only Period"),

    /**
     * Offer Only Period
     */
    OFFER_ONLY_PERIOD('V', "Offer Only Period");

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
            case 'A' -> Optional.of(BID_ONLY_PERIOD);
            case 'V' -> Optional.of(OFFER_ONLY_PERIOD);
            default -> Optional.empty();
        };
    }
}
