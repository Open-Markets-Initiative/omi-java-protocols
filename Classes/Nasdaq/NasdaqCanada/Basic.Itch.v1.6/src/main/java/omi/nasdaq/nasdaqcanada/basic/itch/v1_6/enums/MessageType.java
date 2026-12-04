package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Combined Quotation Report of the Nasdaq Canada best bid and offer, with size attributed to the CXC and CX2 trading books.
     */
    QUOTATION_MESSAGE('C', "Combined Quotation Report of the Nasdaq Canada best bid and offer, with size attributed to the CXC and CX2 trading books."),

    /**
     * Relays all transactions available from or reported by the three Nasdaq Canada Trading Books for the current business day.
     */
    TRADE_REPORT_MESSAGE('T', "Relays all transactions available from or reported by the three Nasdaq Canada Trading Books for the current business day."),

    /**
     * Sent if a Trade is cancelled during the same day as its execution.
     */
    TRADE_BREAK_MESSAGE('X', "Sent if a Trade is cancelled during the same day as its execution."),

    /**
     * Sent if a Trade is corrected during the same day as its execution.
     */
    TRADE_CORRECTION_MESSAGE('Z', "Sent if a Trade is corrected during the same day as its execution."),

    /**
     * Issued to indicate a market state event.
     */
    SYSTEM_EVENT_MESSAGE('S', "Issued to indicate a market state event."),

    /**
     * Disseminated at the start of each trading day for all active symbols in the Nasdaq Execution system.
     */
    STOCK_DIRECTORY_MESSAGE('R', "Disseminated at the start of each trading day for all active symbols in the Nasdaq Execution system."),

    /**
     * Indicates the current trading status of a stock.
     */
    STOCK_STATUS_MESSAGE('H', "Indicates the current trading status of a stock."),

    /**
     * Published once at 4:15PM and again at 5:15PM, including all traded symbols from the day.
     */
    END_OF_DAY_TRADE_SUMMARY_MESSAGE('D', "Published once at 4:15PM and again at 5:15PM, including all traded symbols from the day."),

    /**
     * Previous Day Adjusted Close Price, sent at 7:00AM to reflect any adjustments made overnight.
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('G', "Previous Day Adjusted Close Price, sent at 7:00AM to reflect any adjustments made overnight.");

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
            case 'C' -> Optional.of(QUOTATION_MESSAGE);
            case 'T' -> Optional.of(TRADE_REPORT_MESSAGE);
            case 'X' -> Optional.of(TRADE_BREAK_MESSAGE);
            case 'Z' -> Optional.of(TRADE_CORRECTION_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'R' -> Optional.of(STOCK_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(STOCK_STATUS_MESSAGE);
            case 'D' -> Optional.of(END_OF_DAY_TRADE_SUMMARY_MESSAGE);
            case 'G' -> Optional.of(ADJUSTED_CLOSING_PRICE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
