package omi.flyweights.finra.trace.atds.dfi.v2_1.enums;

/**
 * Administrative message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdministrativeMessageType {

    /**
     * Price summary message disseminated for each agency debt security that traded during the day during the normal trading hours
     */
    DAILY_TRADE_SUMMARY_MESSAGE('E'),

    /**
     * Disseminated when a trading halt is instituted or removed for an agency debt security
     */
    TRADING_HALT_MESSAGE('H'),

    /**
     * Free-form text message format to relay general administrative information
     */
    GENERAL_ADMINISTRATIVE_MESSAGE('A'),

    /**
     * End of day market breadth aggregate data for Trace eligible publicly traded securities
     */
    MARKET_BREADTH_MESSAGE('1'),

    /**
     * End of day market sentiment aggregate data for all securities
     */
    MARKET_SENTIMENT_ALL_SECURITIES_MESSAGE('2'),

    /**
     * End of day market sentiment aggregate data for Fannie Mae issues
     */
    MARKET_SENTIMENT_FANNIE_MAE_MESSAGE('3'),

    /**
     * End of day market sentiment aggregate data for Federal Home Loan Bank issues
     */
    MARKET_SENTIMENT_FHLB_MESSAGE('4'),

    /**
     * End of day market sentiment aggregate data for Freddie Mac issues
     */
    MARKET_SENTIMENT_FREDDIE_MAC_MESSAGE('5');

    private static final AdministrativeMessageType[] BY_WIRE = new AdministrativeMessageType[256];

    static {
        for (AdministrativeMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AdministrativeMessageType(char wire) {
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
    public static AdministrativeMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
