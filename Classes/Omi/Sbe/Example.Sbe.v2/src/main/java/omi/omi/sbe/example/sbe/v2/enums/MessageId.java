package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * MessageId
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageId {

    /**
     * OpraNbboQuote
     */
    OPRA_NBBO_QUOTE(16, "OpraNbboQuote"),

    /**
     * OpraLastSale
     */
    OPRA_LAST_SALE(17, "OpraLastSale"),

    /**
     * OpraOpenInterest
     */
    OPRA_OPEN_INTEREST(18, "OpraOpenInterest"),

    /**
     * OpraEndOfDaySummary
     */
    OPRA_END_OF_DAY_SUMMARY(19, "OpraEndOfDaySummary"),

    /**
     * OrderMessage
     */
    ORDER_MESSAGE(20, "OrderMessage"),

    /**
     * MarketStateMessage
     */
    MARKET_STATE_MESSAGE(21, "MarketStateMessage"),

    /**
     * InstrumentDefinition
     */
    INSTRUMENT_DEFINITION(24, "InstrumentDefinition"),

    /**
     * OpraAdministrative
     */
    OPRA_ADMINISTRATIVE(25, "OpraAdministrative"),

    /**
     * OpraControl
     */
    OPRA_CONTROL(26, "OpraControl"),

    /**
     * OpraUnderlyingValue
     */
    OPRA_UNDERLYING_VALUE(27, "OpraUnderlyingValue"),

    /**
     * Unset
     */
    UNSET(65535, "Unset");

    private final int wire;

    private final String description;

    MessageId(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MessageId> fromWire(int wire) {
        return switch (wire) {
            case 16 -> Optional.of(OPRA_NBBO_QUOTE);
            case 17 -> Optional.of(OPRA_LAST_SALE);
            case 18 -> Optional.of(OPRA_OPEN_INTEREST);
            case 19 -> Optional.of(OPRA_END_OF_DAY_SUMMARY);
            case 20 -> Optional.of(ORDER_MESSAGE);
            case 21 -> Optional.of(MARKET_STATE_MESSAGE);
            case 24 -> Optional.of(INSTRUMENT_DEFINITION);
            case 25 -> Optional.of(OPRA_ADMINISTRATIVE);
            case 26 -> Optional.of(OPRA_CONTROL);
            case 27 -> Optional.of(OPRA_UNDERLYING_VALUE);
            case 65535 -> Optional.of(UNSET);
            default -> Optional.empty();
        };
    }
}
