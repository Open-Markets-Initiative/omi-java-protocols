package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

/**
 * eQuote Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteAction {

    /**
     * New eQuote / New complex eQuote
     */
    NEW_E_QUOTE('N'),

    /**
     * Cancel eQuote / Cancel pending complex eQuote
     */
    CANCEL_E_QUOTE('C'),

    /**
     * Replace eQuote / Replace complex eQuote
     */
    REPLACE_E_QUOTE('R');

    private static final EQuoteAction[] BY_WIRE = new EQuoteAction[256];

    static {
        for (EQuoteAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EQuoteAction(char wire) {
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
    public static EQuoteAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
