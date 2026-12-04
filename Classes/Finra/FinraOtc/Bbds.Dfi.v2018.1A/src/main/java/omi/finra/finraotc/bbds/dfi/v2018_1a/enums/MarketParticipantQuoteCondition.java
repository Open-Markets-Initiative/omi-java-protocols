package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * The Market Participant Quote Condition field indicates the current quotation state for a Market Participant in a given OTCBB issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketParticipantQuoteCondition {

    /**
     * Open
     */
    OPEN('O', "Open"),

    /**
     * Closed
     */
    CLOSED('C', "Closed"),

    /**
     * Periodic Indicative Other Securities
     */
    PERIODIC_INDICATIVE_OTHER_SECURITIES('I', "Periodic Indicative Other Securities"),

    /**
     * Real-time quotes
     */
    REAL_TIME_QUOTES('K', "Real-time quotes"),

    /**
     * Periodic, indicative quotes
     */
    PERIODIC_INDICATIVE_QUOTES('L', "Periodic, indicative quotes");

    private final char wire;

    private final String description;

    MarketParticipantQuoteCondition(char wire, String description) {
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
    public static Optional<MarketParticipantQuoteCondition> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPEN);
            case 'C' -> Optional.of(CLOSED);
            case 'I' -> Optional.of(PERIODIC_INDICATIVE_OTHER_SECURITIES);
            case 'K' -> Optional.of(REAL_TIME_QUOTES);
            case 'L' -> Optional.of(PERIODIC_INDICATIVE_QUOTES);
            default -> Optional.empty();
        };
    }
}
