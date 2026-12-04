package omi.euronext.optiq.marketdatagateway.sbe.v4_11.enums;

import java.util.Optional;

/**
 * derivativesMarketModel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DerivativesMarketModel {

    /**
     * NoSyntheticQuote
     */
    NO_SYNTHETIC_QUOTE((short) 0, "NoSyntheticQuote"),

    /**
     * SpontaneousImpliedMatching
     */
    SPONTANEOUS_IMPLIED_MATCHING((short) 1, "SpontaneousImpliedMatching"),

    /**
     * EventDrivenImpliedMatching
     */
    EVENT_DRIVEN_IMPLIED_MATCHING((short) 2, "EventDrivenImpliedMatching"),

    /**
     * derivativesMarketModel
     */
    NO_VALUE((short) 255, "derivativesMarketModel");

    private final short wire;

    private final String description;

    DerivativesMarketModel(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<DerivativesMarketModel> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_SYNTHETIC_QUOTE);
            case 1 -> Optional.of(SPONTANEOUS_IMPLIED_MATCHING);
            case 2 -> Optional.of(EVENT_DRIVEN_IMPLIED_MATCHING);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
