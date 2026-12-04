package omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Tradelogiq's BBO will broadcast real-time updates every time Tradelogiq's top of book changes.
     */
    QUOTE_MESSAGE('W'),

    /**
     * Relays all transactions available from or reported by Tradelogiq's two trading books for the current business day.
     */
    TRADE_REPORT_MESSAGE('T'),

    /**
     * If trade is cancelled or busted during the day Trade Bust Message will be sent.
     */
    TRADE_BUST_MESSAGE('N'),

    /**
     * Trade amendments during the day will send this message.
     */
    TRADE_CORRECTION_MESSAGE('M'),

    /**
     * The system event message is used to signal a market or a data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At start of each trading day, OSI disseminates stock directory messages for supported securities.
     */
    STOCK_DIRECTORY_MESSAGE('R'),

    /**
     * Extended Stock Directory are for Special stock symbols eg warrants debentures rights.
     */
    EXTENDED_STOCK_DIRECTORY_MESSAGE('r'),

    /**
     * This message indicates the current trading status of a stock.
     */
    STOCK_STATUS_MESSAGE('H');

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
