package omi.tmx.tsx.quantumfeedlevel1.xmt.v2_6.enums;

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
     * Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J', "Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day."),

    /**
     * A trade message is produced each time a trade occurs
     */
    TRADE_REPORT_MESSAGE('s', "A trade message is produced each time a trade occurs"),

    /**
     * A Trade Cancelled message is produced each time a trade is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('t', "A Trade Cancelled message is produced each time a trade is cancelled."),

    /**
     * A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks.
     */
    MOC_IMBALANCE_MESSAGE('u', "A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks."),

    /**
     * A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on.
     */
    STOCK_STATUS_MESSAGE('v', "A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on."),

    /**
     * A Quote message contains the latest Bid and Ask information for a symbol.
     */
    QUOTE_MESSAGE('w', "A Quote message contains the latest Bid and Ask information for a symbol.");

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
            case 's' -> Optional.of(TRADE_REPORT_MESSAGE);
            case 't' -> Optional.of(TRADE_CANCELLED_MESSAGE);
            case 'u' -> Optional.of(MOC_IMBALANCE_MESSAGE);
            case 'v' -> Optional.of(STOCK_STATUS_MESSAGE);
            case 'w' -> Optional.of(QUOTE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
