package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Identifies if the reported trade price includes remuneration
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Remuneration {

    /**
     * Commission Is Included In The Price
     */
    COMMISSION_IS_INCLUDED_IN_THE_PRICE('C'),

    /**
     * A Markup Or Markdown Is Included In The Price
     */
    A_MARKUP_OR_MARKDOWN_IS_INCLUDED_IN_THE_PRICE('M'),

    /**
     * No Commission Or Markup Markdown Is Included In The Price
     */
    NO_COMMISSION_OR_MARKUP_MARKDOWN_IS_INCLUDED_IN_THE_PRICE('N'),

    /**
     * No Value Assigned On Inter Dealer Trades
     */
    NO_VALUE_ASSIGNED_ON_INTER_DEALER_TRADES(' ');

    private static final Remuneration[] BY_WIRE = new Remuneration[256];

    static {
        for (Remuneration value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Remuneration(char wire) {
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
    public static Remuneration get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
