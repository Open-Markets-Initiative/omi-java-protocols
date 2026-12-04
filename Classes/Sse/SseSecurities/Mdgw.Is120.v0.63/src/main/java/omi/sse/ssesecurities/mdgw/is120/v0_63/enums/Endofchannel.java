package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Channel end flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Endofchannel {

    /**
     * Market data updates have ended
     */
    MARKET_DATA_UPDATES_HAVE_ENDED('Y', "Market data updates have ended"),

    /**
     * Market data updates have not ended
     */
    MARKET_DATA_UPDATES_HAVE_NOT_ENDED('N', "Market data updates have not ended");

    private final char wire;

    private final String description;

    Endofchannel(char wire, String description) {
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
    public static Optional<Endofchannel> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(MARKET_DATA_UPDATES_HAVE_ENDED);
            case 'N' -> Optional.of(MARKET_DATA_UPDATES_HAVE_NOT_ENDED);
            default -> Optional.empty();
        };
    }
}
