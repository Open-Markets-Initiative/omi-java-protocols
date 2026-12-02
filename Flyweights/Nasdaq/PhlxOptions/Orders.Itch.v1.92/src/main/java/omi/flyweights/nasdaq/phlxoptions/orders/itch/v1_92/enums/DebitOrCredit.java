package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Price Debit or Credit value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DebitOrCredit {

    /**
     * Net Debit
     */
    NET_DEBIT('D'),

    /**
     * Net Credit
     */
    NET_CREDIT('C'),

    /**
     * Even (or Market Order)
     */
    EVEN_OR_MARKET_ORDER(' '),

    /**
     * Anonymous
     */
    ANONYMOUS('*');

    private static final DebitOrCredit[] BY_WIRE = new DebitOrCredit[256];

    static {
        for (DebitOrCredit value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DebitOrCredit(char wire) {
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
    public static DebitOrCredit get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
