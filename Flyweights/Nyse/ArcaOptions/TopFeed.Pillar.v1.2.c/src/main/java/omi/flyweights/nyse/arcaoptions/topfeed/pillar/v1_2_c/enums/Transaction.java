package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_c.enums;

/**
 * Settlement related conditions. Valid values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Transaction {

    /**
     * Transaction is a late report of the opening trade, but is in the correct sequence
     */
    OPENING_TRADE_IN_SEQUENCE('H'),

    /**
     * Transaction is a late report of the opening trade and is out of sequence
     */
    OPENING_TRADE_OUT_OF_SEQUENCE('F'),

    /**
     * Transaction is being reported late, but is in the correct sequence
     */
    IN_SEQUENCE('D'),

    /**
     * Transaction is being reported late and is out of sequence
     */
    OUT_OF_SEQUENCE('B');

    private static final Transaction[] BY_WIRE = new Transaction[256];

    static {
        for (Transaction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Transaction(char wire) {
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
    public static Transaction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
