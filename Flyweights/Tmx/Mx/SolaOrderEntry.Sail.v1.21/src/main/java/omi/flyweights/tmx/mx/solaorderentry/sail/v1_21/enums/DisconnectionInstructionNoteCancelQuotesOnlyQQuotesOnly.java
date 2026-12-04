package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Type of cancellation: A = All Q = QuotesOnly O = OrdersOnly S = StopOrdersOnly M = MarketOrdersOnly
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly {

    /**
     * All
     */
    ALL('A'),

    /**
     * Quotes Only
     */
    QUOTES_ONLY('Q'),

    /**
     * Orders Only
     */
    ORDERS_ONLY('O'),

    /**
     * Stop Orders Only
     */
    STOP_ORDERS_ONLY('S'),

    /**
     * Market Orders Only
     */
    MARKET_ORDERS_ONLY('M');

    private static final DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly[] BY_WIRE = new DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly[256];

    static {
        for (DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly(char wire) {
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
    public static DisconnectionInstructionNoteCancelQuotesOnlyQQuotesOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
