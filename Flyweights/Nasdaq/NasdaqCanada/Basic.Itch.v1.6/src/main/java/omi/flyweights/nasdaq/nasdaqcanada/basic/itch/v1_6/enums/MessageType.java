package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Combined Quotation Report of the Nasdaq Canada best bid and offer, with size attributed to the CXC and CX2 trading books.
     */
    QUOTATION_MESSAGE('C'),

    /**
     * Relays all transactions available from or reported by the three Nasdaq Canada Trading Books for the current business day.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * Sent if a Trade is cancelled during the same day as its execution.
     */
    TRADE_BREAK_MESSAGE('X'),

    /**
     * Sent if a Trade is corrected during the same day as its execution.
     */
    TRADE_CORRECTION_MESSAGE('Z'),

    /**
     * Issued to indicate a market state event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Disseminated at the start of each trading day for all active symbols in the Nasdaq Execution system.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Indicates the current trading status of a stock.
     */
    STOCK_STATUS_MESSAGE('H'),

    /**
     * Published once at 4:15PM and again at 5:15PM, including all traded symbols from the day.
     */
    END_OF_DAY_TRADE_SUMMARY_MESSAGE('D'),

    /**
     * Previous Day Adjusted Close Price, sent at 7:00AM to reflect any adjustments made overnight.
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('G');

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
