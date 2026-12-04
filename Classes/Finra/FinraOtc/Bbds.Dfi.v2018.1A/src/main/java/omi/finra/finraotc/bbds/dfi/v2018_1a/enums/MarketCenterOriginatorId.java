package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * This field indicates the market center or system that originated the message that follows
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterOriginatorId {

    /**
     * Market Center Independent
     */
    MARKET_CENTER_INDEPENDENT('E', "Market Center Independent"),

    /**
     * OTC Bulletin Board
     */
    OTC_BULLETIN_BOARD('U', "OTC Bulletin Board"),

    /**
     * Used for specific Market System Events only
     */
    NASDAQ_OMX_MARKET_SYSTEM('Q', "Used for specific Market System Events only");

    private final char wire;

    private final String description;

    MarketCenterOriginatorId(char wire, String description) {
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
    public static Optional<MarketCenterOriginatorId> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(MARKET_CENTER_INDEPENDENT);
            case 'U' -> Optional.of(OTC_BULLETIN_BOARD);
            case 'Q' -> Optional.of(NASDAQ_OMX_MARKET_SYSTEM);
            default -> Optional.empty();
        };
    }
}
