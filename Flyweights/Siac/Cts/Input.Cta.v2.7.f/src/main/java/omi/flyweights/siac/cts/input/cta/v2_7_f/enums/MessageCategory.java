package omi.flyweights.siac.cts.input.cta.v2_7_f.enums;

/**
 * Message classification (Administrative, Control, Index, Market Status, Prior Day, Trade)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Category Sent From Cts To Participant
     */
    ADMINISTRATIVE('A'),

    /**
     * Control Category Source May Be Either Participant Or Cts Processor
     */
    CONTROL('C'),

    /**
     * Index Category Index Messages Provide Index Value Information For A Security
     */
    INDICES('I'),

    /**
     * Market Status Category Market Status Messages Provide Market Data Information
     */
    MARKET_STATUS('M'),

    /**
     * Prior Day Category Reports Cta Eligible Equity Local Issue Or Bond Trades Corrections Cancels Or Errors For Transactions That Occurred Earlier Than The Current Trading Day
     */
    PRIOR_DAY('P'),

    /**
     * Trade Category Reports Cta Eligible Equity Local Issue Or Bond Trade Information Including Automated Corrections Cancellations Errors Trading Halts Resumes Indications And Imbalances
     */
    TRADE('T');

    private static final MessageCategory[] BY_WIRE = new MessageCategory[256];

    static {
        for (MessageCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageCategory(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
