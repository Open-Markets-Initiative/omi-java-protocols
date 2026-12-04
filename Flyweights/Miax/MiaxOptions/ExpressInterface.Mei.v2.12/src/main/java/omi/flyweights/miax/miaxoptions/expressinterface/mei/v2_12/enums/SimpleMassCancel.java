package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_12.enums;

/**
 * Request to Mass Cancel all Simple liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassCancel {

    /**
     * Standard Mass Cancel Mass Cancel Simple Quotes And E Quotes
     */
    STANDARD_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('Y'),

    /**
     * Do Not Mass Cancel Simple Quotes And E Quotes
     */
    DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('N'),

    /**
     * (Hybrid Mass Cancel) Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones.
     */
    HYBRID_MASS_CANCEL_MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION('Q'),

    /**
     * Selective Liquidity Auto Purge Slap When Used Complex Mass Cancel Must Be N
     */
    SELECTIVE_LIQUIDITY_AUTO_PURGE_SLAP_WHEN_USED_COMPLEX_MASS_CANCEL_MUST_BE_N('S');

    private static final SimpleMassCancel[] BY_WIRE = new SimpleMassCancel[256];

    static {
        for (SimpleMassCancel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleMassCancel(char wire) {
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
    public static SimpleMassCancel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
