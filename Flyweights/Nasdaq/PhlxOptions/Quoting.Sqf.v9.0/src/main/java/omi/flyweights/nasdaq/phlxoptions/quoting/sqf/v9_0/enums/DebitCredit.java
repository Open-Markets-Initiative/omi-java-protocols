package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

/**
 * Indicates whether the specified sweep price is debit or credit: D=Sweep Price is Debit, C=Sweep Price is Credit, space=Sweep Price is 0.0
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DebitCredit {

    /**
     * Sweep Price is Debit
     */
    DEBIT('D'),

    /**
     * Sweep Price is Credit
     */
    CREDIT('C'),

    /**
     * Sweep Price is 0.0
     */
    ZERO(' ');

    private static final DebitCredit[] BY_WIRE = new DebitCredit[256];

    static {
        for (DebitCredit value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DebitCredit(char wire) {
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
    public static DebitCredit get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
