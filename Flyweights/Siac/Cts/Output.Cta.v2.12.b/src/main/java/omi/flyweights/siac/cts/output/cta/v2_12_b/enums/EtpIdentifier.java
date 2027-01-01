package omi.flyweights.siac.cts.output.cta.v2_12_b.enums;

/**
 * Identifies whether the symbol is an ETP
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtpIdentifier {

    /**
     * Symbol Is Not An Etp
     */
    SYMBOL_IS_NOT_AN_ETP('0'),

    /**
     * Symbol Is An Etp
     */
    SYMBOL_IS_AN_ETP('1');

    private static final EtpIdentifier[] BY_WIRE = new EtpIdentifier[256];

    static {
        for (EtpIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EtpIdentifier(char wire) {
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
    public static EtpIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
