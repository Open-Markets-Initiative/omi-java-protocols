package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * A=Auction Response, M=SQF Market Sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsarType {

    /**
     * Auction Response
     */
    AUCTION_RESPONSE('A', "Auction Response"),

    /**
     * SQF Market Sweep
     */
    MARKET_SWEEP('M', "SQF Market Sweep");

    private final char wire;

    private final String description;

    MsarType(char wire, String description) {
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
    public static Optional<MsarType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AUCTION_RESPONSE);
            case 'M' -> Optional.of(MARKET_SWEEP);
            default -> Optional.empty();
        };
    }
}
