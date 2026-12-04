package omi.siac.cts.input.cta.v2_8_b.enums;

import java.util.Optional;

/**
 * Message classification (Administrative, Control, Index, Market Status, Prior Day, Trade)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Category Sent From Cts To Participant
     */
    ADMINISTRATIVE('A', "Administrative Category Sent From Cts To Participant"),

    /**
     * Control Category Source May Be Either Participant Or Cts Processor
     */
    CONTROL('C', "Control Category Source May Be Either Participant Or Cts Processor"),

    /**
     * Index Category Index Messages Provide Index Value Information For A Security
     */
    INDICES('I', "Index Category Index Messages Provide Index Value Information For A Security"),

    /**
     * Market Status Category Market Status Messages Provide Market Data Information
     */
    MARKET_STATUS('M', "Market Status Category Market Status Messages Provide Market Data Information"),

    /**
     * Prior Day Category Reports Cta Eligible Equity Local Issue Or Bond Trades Corrections Cancels Or Errors For Transactions That Occurred Earlier Than The Current Trading Day
     */
    PRIOR_DAY('P', "Prior Day Category Reports Cta Eligible Equity Local Issue Or Bond Trades Corrections Cancels Or Errors For Transactions That Occurred Earlier Than The Current Trading Day"),

    /**
     * Trade Category Reports Cta Eligible Equity Local Issue Or Bond Trade Information Including Automated Corrections Cancellations Errors Trading Halts Resumes Indications And Imbalances
     */
    TRADE('T', "Trade Category Reports Cta Eligible Equity Local Issue Or Bond Trade Information Including Automated Corrections Cancellations Errors Trading Halts Resumes Indications And Imbalances");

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
            case 'I' -> Optional.of(INDICES);
            case 'M' -> Optional.of(MARKET_STATUS);
            case 'P' -> Optional.of(PRIOR_DAY);
            case 'T' -> Optional.of(TRADE);
            default -> Optional.empty();
        };
    }
}
