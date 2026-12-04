package omi.bmv.bmvmarketdata.product26.intra.v1_1.enums;

import java.util.Optional;

/**
 * Reason for the change of status. See Catalogue of reasons. on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Normal Operation
     */
    NORMAL_OPERATION('N', "Normal Operation"),

    /**
     * Volatility Bidding Session
     */
    VOLATILITY_BIDDING_SESSION('H', "Volatility Bidding Session"),

    /**
     * Startup Of The Volatility Bidding Session
     */
    STARTUP_OF_THE_VOLATILITY_BIDDING_SESSION('A', "Startup Of The Volatility Bidding Session"),

    /**
     * End Of The Volatility Bidding Session
     */
    END_OF_THE_VOLATILITY_BIDDING_SESSION('B', "End Of The Volatility Bidding Session"),

    /**
     * Awaiting News
     */
    AWAITING_NEWS('Q', "Awaiting News"),

    /**
     * Static Price Band Breach
     */
    STATIC_PRICE_BAND_BREACH('S', "Static Price Band Breach"),

    /**
     * Suspension Due To Markets Surveillance
     */
    SUSPENSION_DUE_TO_MARKETS_SURVEILLANCE('M', "Suspension Due To Markets Surveillance"),

    /**
     * Suspension From The Market Of Origin
     */
    SUSPENSION_FROM_THE_MARKET_OF_ORIGIN('O', "Suspension From The Market Of Origin"),

    /**
     * Without Compliance
     */
    WITHOUT_COMPLIANCE('C', "Without Compliance"),

    /**
     * Startup Of The Interest Notice
     */
    STARTUP_OF_THE_INTEREST_NOTICE('I', "Startup Of The Interest Notice");

    private final char wire;

    private final String description;

    Reason(char wire, String description) {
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
    public static Optional<Reason> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NORMAL_OPERATION);
            case 'H' -> Optional.of(VOLATILITY_BIDDING_SESSION);
            case 'A' -> Optional.of(STARTUP_OF_THE_VOLATILITY_BIDDING_SESSION);
            case 'B' -> Optional.of(END_OF_THE_VOLATILITY_BIDDING_SESSION);
            case 'Q' -> Optional.of(AWAITING_NEWS);
            case 'S' -> Optional.of(STATIC_PRICE_BAND_BREACH);
            case 'M' -> Optional.of(SUSPENSION_DUE_TO_MARKETS_SURVEILLANCE);
            case 'O' -> Optional.of(SUSPENSION_FROM_THE_MARKET_OF_ORIGIN);
            case 'C' -> Optional.of(WITHOUT_COMPLIANCE);
            case 'I' -> Optional.of(STARTUP_OF_THE_INTEREST_NOTICE);
            default -> Optional.empty();
        };
    }
}
