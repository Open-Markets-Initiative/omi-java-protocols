package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * System Event Messages is used to signal key market or data feed control events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * The following message is used to relay trade transactions that are reported for the current business day. Please note that Nasdaq only reports one-side of a trade execution on the Last Sale feeds.
     */
    TRADE_REPORT_MESSAGE('e'),

    /**
     * The following message is used in the event that a transaction is cancelled on the same business day that it is reported.
     */
    TRADE_CANCEL_ERROR_MESSAGE('o'),

    /**
     * The following message is used in the event that a trade transaction is corrected on the same business day that it is reported.
     */
    TRADE_CORRECTION_MESSAGE('b'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Nasdaq processes orders based on the most Reg SHO Restriction status value.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * At the start of each trading day, Nasdaq disseminates stock directory messages for all active Nasdaq and non Nasdaq listed security symbols.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * At the start of each trading day, Nasdaq disseminates the adjusted closing price for all active symbols in the Nasdaq system.
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('g'),

    /**
     * At the close of each trading day, Nasdaq will disseminate end of day trade summary messages for all active Nasdaq- and non-Nasdaq-listed securities.
     */
    END_OF_DAY_TRADE_SUMMARY_MESSAGE('p'),

    /**
     * Nasdaq will disseminate IPO messages from the UTP feeds for Initial Public Offerings for all Nasdaq-listed securities.
     */
    IPO_INFORMATION_MESSAGE('i'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels.
     */
    MWCB_STATUS_MESSAGE('W'),

    /**
     * Indicates the anticipated IPO quotation release time of a security.
     */
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('k'),

    /**
     * An Operational Halt means that there has been an interruption of service on the identified security impacting only the designated Market Center.
     */
    OPERATIONAL_HALT_MESSAGE('h');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
