package omi.siac.cqs.input.cta.v2_10_b.enums;

import java.util.Optional;

/**
 * Message classification (Administrative, Control, Index, Market Status, Prior Day, Trade)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Category Sent From Cqs To Participant
     */
    ADMINISTRATIVE('A', "Administrative Category Sent From Cqs To Participant"),

    /**
     * Control Category Source May Be Either Participant Or Cqs Processor
     */
    CONTROL('C', "Control Category Source May Be Either Participant Or Cqs Processor"),

    /**
     * Quote Category Reports Cta Eligible Equity Local Issue Or Bond Quote Information Including Round Lot And Odd Lot Bids And Offers
     */
    QUOTE('Q', "Quote Category Reports Cta Eligible Equity Local Issue Or Bond Quote Information Including Round Lot And Odd Lot Bids And Offers"),

    /**
     * Trade Category Reports Trading Status Events For Cta Eligible Equity Local Issue Or Bond Information
     */
    TRADE('T', "Trade Category Reports Trading Status Events For Cta Eligible Equity Local Issue Or Bond Information");

    private final char wire;

    private final String description;

    MessageCategory(char wire, String description) {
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
    public static Optional<MessageCategory> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADMINISTRATIVE);
            case 'C' -> Optional.of(CONTROL);
            case 'Q' -> Optional.of(QUOTE);
            case 'T' -> Optional.of(TRADE);
            default -> Optional.empty();
        };
    }
}
