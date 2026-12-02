package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * The reason the trade was broken. See currently supported Broken Trade Reasons table below. Clients should anticipate additions to this list and thus support all capital letters of the English alphabet.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokenTradeReason {

    /**
     * Erroneous — The trade was deemed clearly erroneous.
     */
    ERRONEOUS('E'),

    /**
     * Consent — The two parties mutually agreed to break the trade.
     */
    CONSENT('C'),

    /**
     * Supervisory — The trade was manually broken by a NASDAQ supervisory terminal.
     */
    SUPERVISORY('S'),

    /**
     * External — The trade was broken by an external third party.
     */
    EXTERNAL('X');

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
