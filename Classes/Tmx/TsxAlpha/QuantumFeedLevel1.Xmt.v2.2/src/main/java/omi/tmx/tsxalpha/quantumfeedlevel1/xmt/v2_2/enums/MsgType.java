package omi.tmx.tsxalpha.quantumfeedlevel1.xmt.v2_2.enums;

import java.util.Optional;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0', "The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive."),

    /**
     * Symbol Status messages contain information regarding equity, debenture, or trading Instruments for the current trading day for the Alpha and Alpha X/ DRK market. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J', "Symbol Status messages contain information regarding equity, debenture, or trading Instruments for the current trading day for the Alpha and Alpha X/ DRK market. One message is disseminated for each valid symbol at the beginning of each trading day."),

    /**
     * A Trade message is generated each time a trade occurs.
     */
    TRADE_MESSAGE('s', "A Trade message is generated each time a trade occurs."),

    /**
     * A Trade Cancelled message is generated each time a trade is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('t', "A Trade Cancelled message is generated each time a trade is cancelled."),

    /**
     * A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock.
     */
    STOCK_STATUS_MESSAGE('v', "A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock."),

    /**
     * An Equity Quote message contains the latest Bid and Ask information for a symbol.
     */
    EQUITY_QUOTE_MESSAGE('w', "An Equity Quote message contains the latest Bid and Ask information for a symbol.");

    private final char wire;

    private final String description;

    MsgType(char wire, String description) {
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
    public static Optional<MsgType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(HEARTBEAT);
            case 'J' -> Optional.of(SYMBOL_STATUS_MESSAGE);
            case 's' -> Optional.of(TRADE_MESSAGE);
            case 't' -> Optional.of(TRADE_CANCELLED_MESSAGE);
            case 'v' -> Optional.of(STOCK_STATUS_MESSAGE);
            case 'w' -> Optional.of(EQUITY_QUOTE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
