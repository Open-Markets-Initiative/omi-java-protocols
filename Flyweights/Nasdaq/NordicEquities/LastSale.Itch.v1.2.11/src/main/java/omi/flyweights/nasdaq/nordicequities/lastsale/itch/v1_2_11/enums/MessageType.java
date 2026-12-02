package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Adjusted closing price disseminated for all active symbols at the start of each trading day
     */
    ADJUSTED_CLOSING_PRICE_MESSAGE('G'),

    /**
     * Relays on exchange trade transactions executed or deferred to the current business day
     */
    ON_EXCHANGE_TRADE_MESSAGE('T'),

    /**
     * Relays over the counter and systematic internaliser trade transactions
     */
    OTC_TRADE_MESSAGE('Z');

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
