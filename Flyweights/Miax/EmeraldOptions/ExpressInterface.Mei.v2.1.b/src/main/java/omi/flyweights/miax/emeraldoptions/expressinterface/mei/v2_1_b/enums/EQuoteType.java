package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums;

/**
 * Type of eQuote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EQuoteType {

    /**
     * OPG (good for Opening transaction only)
     */
    OPG('O'),

    /**
     * AOC (good for specified Event only)
     */
    AOC('A'),

    /**
     * IOC (Immediate match or cancel)
     */
    IOC('I'),

    /**
     * FOK (Fill-Or-Kill; IOC+All-or-None)
     */
    FOK('F'),

    /**
     * ISO (IOC; Ignore ABBO and match)
     */
    ISO('S'),

    /**
     * n/a (Future use)
     */
    FUTURE_USE('P');

    private static final EQuoteType[] BY_WIRE = new EQuoteType[256];

    static {
        for (EQuoteType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EQuoteType(char wire) {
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
    public static EQuoteType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
