package omi.nasdaq.index.gids.itch.v1_0_i.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * For every second during which there is at least one payload message, the seconds since the Unix epoch.
     */
    TIMESTAMP_SECONDS_MESSAGE('T', "For every second during which there is at least one payload message, the seconds since the Unix epoch."),

    /**
     * Signals a data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S', "Signals a data feed handler event."),

    /**
     * Relays instrument level or reference data for Nasdaq and third party indexes.
     */
    INDEX_DIRECTORY_MESSAGE('R', "Relays instrument level or reference data for Nasdaq and third party indexes."),

    /**
     * Relays the component securities for select Nasdaq indexes.
     */
    ISSUE_SYMBOL_PARTICIPATION_MESSAGE('P', "Relays the component securities for select Nasdaq indexes."),

    /**
     * The Intraday Index Value for a given instrument, disseminated at a defined frequency and schedule.
     */
    INTRADAY_INDEX_VALUE_MESSAGE('I', "The Intraday Index Value for a given instrument, disseminated at a defined frequency and schedule."),

    /**
     * Sends the official settlement price and settlement session used to settle cash derivatives on financial products when they expire.
     */
    SETTLEMENT_VALUE_MESSAGE('A', "Sends the official settlement price and settlement session used to settle cash derivatives on financial products when they expire."),

    /**
     * Relays the summary of the current trading day's activity for an equity index.
     */
    EQUITIES_SUMMARY_MESSAGE('F', "Relays the summary of the current trading day's activity for an equity index."),

    /**
     * Relays the summary of the current trading day's activity for a fixed income index.
     */
    FIXED_INCOME_SUMMARY_MESSAGE('B', "Relays the summary of the current trading day's activity for a fixed income index."),

    /**
     * Relays the summary of the current trading day's activity for a commodity index.
     */
    COMMODITY_SUMMARY_MESSAGE('C', "Relays the summary of the current trading day's activity for a commodity index."),

    /**
     * Provides the symbols and values of the prior day's closing ETP valuations, disseminated as part of the pre-opening processes.
     */
    ETP_DIRECTORY_AND_DAILY_VALUATION_MESSAGE('D', "Provides the symbols and values of the prior day's closing ETP valuations, disseminated as part of the pre-opening processes."),

    /**
     * Disseminates the Intraday Portfolio Value (IPV) of an ETF or the Intra-Day Indicative Value (IIV) of an ETMF.
     */
    ETP_INTRA_DAY_VALUATION_MESSAGE('E', "Disseminates the Intraday Portfolio Value (IPV) of an ETF or the Intra-Day Indicative Value (IIV) of an ETMF."),

    /**
     * Relays the summary of the current trading day's IPV activity for an ETF or the IIV activity for an ETMF.
     */
    ETP_SUMMARY_MESSAGE('V', "Relays the summary of the current trading day's IPV activity for an ETF or the IIV activity for an ETMF.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TIMESTAMP_SECONDS_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'R' -> Optional.of(INDEX_DIRECTORY_MESSAGE);
            case 'P' -> Optional.of(ISSUE_SYMBOL_PARTICIPATION_MESSAGE);
            case 'I' -> Optional.of(INTRADAY_INDEX_VALUE_MESSAGE);
            case 'A' -> Optional.of(SETTLEMENT_VALUE_MESSAGE);
            case 'F' -> Optional.of(EQUITIES_SUMMARY_MESSAGE);
            case 'B' -> Optional.of(FIXED_INCOME_SUMMARY_MESSAGE);
            case 'C' -> Optional.of(COMMODITY_SUMMARY_MESSAGE);
            case 'D' -> Optional.of(ETP_DIRECTORY_AND_DAILY_VALUATION_MESSAGE);
            case 'E' -> Optional.of(ETP_INTRA_DAY_VALUATION_MESSAGE);
            case 'V' -> Optional.of(ETP_SUMMARY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
