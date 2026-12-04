package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Category byte; paired with Message Type to identify the terminal message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageCategory {

    /**
     * Administrative Category
     */
    ADMINISTRATIVE('A'),

    /**
     * Control Category
     */
    CONTROL('C'),

    /**
     * Index Category Index Messages Are Used To Provide Index Value Information Of A Security
     */
    INDICES('I'),

    /**
     * Market Status Category Market Status Messages Are Used To Provide Market Data Information
     */
    MARKET_STATUS('M'),

    /**
     * Prior Day Category Prior Day Messages Are Used To Report Cta Eligible Equity Local Issue Or Bond Trades Corrections Cancels Or Errors For Transactions That Occurred Earlier Than The Current Trading Day And Had Not Been Reported
     */
    PRIOR_DAY('P'),

    /**
     * Summary Category Summary Messages Are Used To Provide Cta Eligible Equity Local Issue And Bond Summary Information By Security
     */
    SUMMARY('S'),

    /**
     * Trade Category Trade Messages Are Used To Report Cta Eligible Equity Local Issue Or Bond Information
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
