package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The Market status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketStatus {

    /**
     * Pre-Call
     */
    PRE_CALL('P', "Pre-Call"),

    /**
     * Projected Auction
     */
    PROJECTED_AUCTION('J', "Projected Auction"),

    /**
     * Continuous / Auction Event
     */
    CONTINUOUS('T', "Continuous / Auction Event"),

    /**
     * Closing Price Trading
     */
    CLOSING_PRICE_TRADING('C', "Closing Price Trading"),

    /**
     * Run Off, signalling the conclusion of all trading activity pertinent to the instruments listed under the given market
     */
    RUN_OFF('R', "Run Off, signalling the conclusion of all trading activity pertinent to the instruments listed under the given market"),

    /**
     * End of Day
     */
    END_OF_DAY('E', "End of Day"),

    /**
     * Halt
     */
    HALT('H', "Halt");

    private final char wire;

    private final String description;

    MarketStatus(char wire, String description) {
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
    public static Optional<MarketStatus> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PRE_CALL);
            case 'J' -> Optional.of(PROJECTED_AUCTION);
            case 'T' -> Optional.of(CONTINUOUS);
            case 'C' -> Optional.of(CLOSING_PRICE_TRADING);
            case 'R' -> Optional.of(RUN_OFF);
            case 'E' -> Optional.of(END_OF_DAY);
            case 'H' -> Optional.of(HALT);
            default -> Optional.empty();
        };
    }
}
