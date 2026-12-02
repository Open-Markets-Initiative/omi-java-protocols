package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums;

/**
 * The reason the trade was broken
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokenTradeReason {

    /**
     * Consent Both Parties Agreed To Break The Trade
     */
    CONSENT_BOTH_PARTIES_AGREED_TO_BREAK_THE_TRADE('C'),

    /**
     * Supervisory Broken By Biva Market Control
     */
    SUPERVISORY_BROKEN_BY_BIVA_MARKET_CONTROL('S');

    private static final BrokenTradeReason[] BY_WIRE = new BrokenTradeReason[256];

    static {
        for (BrokenTradeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BrokenTradeReason(char wire) {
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
    public static BrokenTradeReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
