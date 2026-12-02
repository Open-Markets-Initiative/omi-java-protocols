package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums;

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
     * The following message is used to relay PSX execution system transactions that are reported for the current business day. Please note that PSX only reports one-side of a trade execution on the PSX Last Sale (PLS) feed and other data feed products.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * The following message is used to relay PSX execution system and TRF trade transactions for Exchange Traded Managed Funds (NextShares) that are reported for the current business day.
     */
    NEXT_SHARES_TRADE_REPORT_MESSAGE('M'),

    /**
     * The following message is used in the event that a PSX trade transaction is cancelled on the same business day that it is reported
     */
    TRADE_CANCEL_ERROR_MESSAGE('X'),

    /**
     * The following message is used in the event that a Nasdaq or TRF trade transaction for an NextShares is cancelled on the same business day that it is reported.
     */
    TRADE_CANCEL_ERROR_FOR_NEXT_SHARES_MESSAGE('O'),

    /**
     * The following message is used in the event that a TRF trade transaction is corrected on the same business day that it is reported.
     */
    TRADE_CORRECTION_MESSAGE('C'),

    /**
     * The following message is used in the event that a TRF trade transaction for a NextShares is corrected on the same business day that it is reported.
     */
    TRADE_CORRECTION_FOR_NEXT_SHARES_MESSAGE('Z'),

    /**
     * PSX uses this administrative message to indicate the current trading status of a security to the trading community.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * For Nasdaq-listed issues, Nasdaq supports a full pre-opening spin of Reg SHO Short Sale Price Test Restricted Indicator messages indicating the Rule 201 status for all active issues. Nasdaq also sends the Reg SHO Short Sale Price Test Restricted Indicator message in the event of an intraday status change. For other exchange-listed issues, Nasdaq relays the Reg SHO Short Sale Price Test Restricted Indicator message when it receives an update from the primary listing exchange.
     */
    REG_SHO_SHORT_SALE_PRICE_TEST_RESTRICTED_INDICATOR_MESSAGE('Y'),

    /**
     * At the start of each trading day, PSX disseminates stock directory messages for all active symbols in the PSX system
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Informs data recipients what the daily MWCB breach points are set to for the current trading day.
     */
    MWCB_DECLINE_LEVEL_MESSAGE('V'),

    /**
     * Informs data recipients when a MWCB has breached one of the established levels
     */
    MWCB_BREACH_MESSAGE('W'),

    /**
     * Nasdaq uses this administrative message to indicate the current trading status of the three market centers operated by Nasdaq.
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
