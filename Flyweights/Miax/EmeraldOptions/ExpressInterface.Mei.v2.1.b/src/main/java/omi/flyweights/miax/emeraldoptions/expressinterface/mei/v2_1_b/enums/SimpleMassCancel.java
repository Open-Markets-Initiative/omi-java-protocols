package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

/**
 * Request to Mass Cancel all Simple liquidities.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassCancel {

    /**
     * Mass Cancel Simple Quotes And E Quotes
     */
    MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('Y'),

    /**
     * Do Not Mass Cancel Simple Quotes And E Quotes
     */
    DO_NOT_MASS_CANCEL_SIMPLE_QUOTES_AND_E_QUOTES('N'),

    /**
     * Mass Cancel Simple Quotes only (Underlying symbol must be filled with valid underlying for this option). eQuotes are not cancelled and do not require reset to send new ones.
     */
    MASS_CANCEL_SIMPLE_QUOTES_ONLY_UNDERLYING_SYMBOL_MUST_BE_FILLED_WITH_VALID_UNDERLYING_FOR_THIS_OPTION('Q');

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
