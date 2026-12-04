package omi._24x._24xequities.memo.sbe.v2_0.enums;

import java.util.Optional;

/**
 * AuctionType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Open
     */
    OPEN('O', "Open"),

    /**
     * Close
     */
    CLOSE('C', "Close"),

    /**
     * IPO
     */
    IPO('I', "IPO"),

    /**
     * Halt
     */
    HALT('H', "Halt"),

    /**
     * VolatilityPause
     */
    VOLATILITY_PAUSE('P', "VolatilityPause"),

    /**
     * AuctionType
     */
    NO_VALUE('0', "AuctionType");

    private final char wire;

    private final String description;

    AuctionType(char wire, String description) {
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
    public static Optional<AuctionType> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPEN);
            case 'C' -> Optional.of(CLOSE);
            case 'I' -> Optional.of(IPO);
            case 'H' -> Optional.of(HALT);
            case 'P' -> Optional.of(VOLATILITY_PAUSE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
