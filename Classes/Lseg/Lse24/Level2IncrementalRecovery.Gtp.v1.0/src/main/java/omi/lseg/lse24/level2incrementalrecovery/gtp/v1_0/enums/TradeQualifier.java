package omi.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Qualifier of the trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeQualifier {

    /**
     * Na
     */
    NA(' ', "Na"),

    /**
     * Closing Price Cross Cpx
     */
    CLOSING_PRICE_CROSS_CPX('C', "Closing Price Cross Cpx"),

    /**
     * Auction Volume Discovery Avd
     */
    AUCTION_VOLUME_DISCOVERY_AVD('A', "Auction Volume Discovery Avd");

    private final char wire;

    private final String description;

    TradeQualifier(char wire, String description) {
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
    public static Optional<TradeQualifier> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NA);
            case 'C' -> Optional.of(CLOSING_PRICE_CROSS_CPX);
            case 'A' -> Optional.of(AUCTION_VOLUME_DISCOVERY_AVD);
            default -> Optional.empty();
        };
    }
}
