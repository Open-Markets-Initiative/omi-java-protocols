package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The Unsolicited Indicator field indicates if the Market Participant is entering an unsolicited quote in a given security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsolicitedIndicator {

    /**
     * Unsolicited Ask
     */
    UNSOLICITED_ASK('A', "Unsolicited Ask"),

    /**
     * Unsolicited Bid
     */
    UNSOLICITED_BID('B', "Unsolicited Bid"),

    /**
     * Unsolicited Bid And Ask
     */
    UNSOLICITED_BID_AND_ASK('U', "Unsolicited Bid And Ask"),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ', "Not applicable");

    private final char wire;

    private final String description;

    UnsolicitedIndicator(char wire, String description) {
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
    public static Optional<UnsolicitedIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(UNSOLICITED_ASK);
            case 'B' -> Optional.of(UNSOLICITED_BID);
            case 'U' -> Optional.of(UNSOLICITED_BID_AND_ASK);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
