package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums;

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
     * The following message is used to relay Nasdaq execution system and TRF trade transactions that are reported for the current business day. Please note that Nasdaq only reports one-side of a trade execution on the Nasdaq Last Sale (NLS) feed and other data feed products.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * The following message is used to relay Nasdaq execution system and TRF trade transactions that are reported for the current business day, for long form trades exceeding the upper limit of a 4-byte price.
     */
    LONG_FORM_TRADE_REPORT_MESSAGE('t'),

    /**
     * The following message is used to relay Nasdaq execution system and TRF trade transactions for Exchange Traded Managed Funds (NextShares) that are reported for the current business day.
     */
    NEXT_SHARES_TRADE_REPORT_MESSAGE('M'),

    /**
     * The following message is used in the event that a Nasdaq or TRF trade transaction is cancelled on the same business day that it is reported.
     */
    TRADE_CANCEL_ERROR_MESSAGE('X'),

    /**
     * The following message is used in the event that a Nasdaq trade transaction, exceeding the upper limit of a 4-byte price, is cancelled on the same business day that it is reported.
     */
    LONG_FORM_TRADE_CANCEL_ERROR_MESSAGE('x'),

    /**
     * The following message is used in the event that a Nasdaq or TRF trade transaction for an NextShares is cancelled on the same business day that it is reported.
     */
    NEXT_SHARES_TRADE_CANCEL_ERROR_MESSAGE('O'),

    /**
     * The following message is used in the event that a TRF trade transaction is corrected on the same business day that it is reported.
     */
    TRADE_CORRECTION_MESSAGE('C'),

    /**
     * The following message is used in the event that a Nasdaq trade transaction is corrected on the same business day that it is reported, only for trades that have exceeded the upper limit of a 4-byte price.
     */
    LONG_FORM_TRADE_CORRECTION_MESSAGE('c'),

    /**
     * The following message is used in the event that a TRF trade transaction for an NextShares is corrected on the same business day that it is reported.
     */
    NEXT_SHARES_TRADE_CORRECTION_MESSAGE('Z'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    STOCK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Nasdaq processes orders based on the most recent Reg SHO Restriction status value.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * At the start of each trading day, Nasdaq disseminates stock directory messages for all active symbols in the Nasdaq system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * At the start of each trading day, Nasdaq disseminates the adjusted closing price for all active symbols in the Nasdaq system.
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('G'),

    /**
     * At the start of each trading day, Nasdaq disseminates the adjusted closing price for all active symbols in the Nasdaq system, only for securities that have exceeded the upper limit of a 4-byte price.
     */
    LONG_FORM_ADJUSTED_CLOSING_PRICE_MESSAGE('g'),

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
    IPO_QUOTING_PERIOD_UPDATE_MESSAGE('K'),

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
