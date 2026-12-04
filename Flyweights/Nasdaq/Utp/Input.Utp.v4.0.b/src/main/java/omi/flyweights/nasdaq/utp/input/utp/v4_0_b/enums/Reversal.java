package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums;

/**
 * Reversal Indicator (Y/N)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reversal {

    /**
     * Transaction Represents A Reversal
     */
    TRANSACTION_REPRESENTS_A_REVERSAL('Y'),

    /**
     * Transaction Does Not Represent A Reversal
     */
    TRANSACTION_DOES_NOT_REPRESENT_A_REVERSAL('N');

    private static final Reversal[] BY_WIRE = new Reversal[256];

    static {
        for (Reversal value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reversal(char wire) {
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
    public static Reversal get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
