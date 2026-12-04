package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * For every second during which there is at least one payload message, the seconds since the Unix epoch.
     */
    TIMESTAMP_SECONDS_MESSAGE('T'),

    /**
     * Signals a data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Relays instrument level or reference data for Nasdaq and third party indexes.
     */
    INDEX_DIRECTORY_MESSAGE('R'),

    /**
     * Relays the component securities for select Nasdaq indexes.
     */
    ISSUE_SYMBOL_PARTICIPATION_MESSAGE('P'),

    /**
     * The Intraday Index Value for a given instrument, disseminated at a defined frequency and schedule.
     */
    INTRADAY_INDEX_VALUE_MESSAGE('I'),

    /**
     * Sends the official settlement price and settlement session used to settle cash derivatives on financial products when they expire.
     */
    SETTLEMENT_VALUE_MESSAGE('A'),

    /**
     * Relays the summary of the current trading day's activity for an equity index.
     */
    EQUITIES_SUMMARY_MESSAGE('F'),

    /**
     * Relays the summary of the current trading day's activity for a fixed income index.
     */
    FIXED_INCOME_SUMMARY_MESSAGE('B'),

    /**
     * Relays the summary of the current trading day's activity for a commodity index.
     */
    COMMODITY_SUMMARY_MESSAGE('C'),

    /**
     * Provides the symbols and values of the prior day's closing ETP valuations, disseminated as part of the pre-opening processes.
     */
    ETP_DIRECTORY_AND_DAILY_VALUATION_MESSAGE('D'),

    /**
     * Disseminates the Intraday Portfolio Value (IPV) of an ETF or the Intra-Day Indicative Value (IIV) of an ETMF.
     */
    ETP_INTRA_DAY_VALUATION_MESSAGE('E'),

    /**
     * Relays the summary of the current trading day's IPV activity for an ETF or the IIV activity for an ETMF.
     */
    ETP_SUMMARY_MESSAGE('V');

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
