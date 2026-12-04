package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

/**
 * Defines type of security specified in “Security ID” field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityIdScope {

    /**
     * Security Id Specifies Option Product Id
     */
    SECURITY_ID_SPECIFIES_OPTION_PRODUCT_ID('P'),

    /**
     * Security Id Specifies Complex Strategy Id
     */
    SECURITY_ID_SPECIFIES_COMPLEX_STRATEGY_ID('S');

    private static final SecurityIdScope[] BY_WIRE = new SecurityIdScope[256];

    static {
        for (SecurityIdScope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityIdScope(char wire) {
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
    public static SecurityIdScope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
