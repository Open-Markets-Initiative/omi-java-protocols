package omi.flyweights.tmx.tsx.quantumfeedlevel1.xmt.v2_8.enums;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0'),

    /**
     * Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J'),

    /**
     * A trade message is produced each time a trade occurs
     */
    TRADE_REPORT_MESSAGE('s'),

    /**
     * A Trade Cancelled message is produced each time a trade is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('t'),

    /**
     * A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks.
     */
    MOC_IMBALANCE_MESSAGE('u'),

    /**
     * A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on.
     */
    STOCK_STATUS_MESSAGE('v'),

    /**
     * A Quote message contains the latest Bid and Ask information for a symbol.
     */
    QUOTE_MESSAGE('w');

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MsgType(char wire) {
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
    public static MsgType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
