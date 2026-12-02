package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * X = new trade, Y = trade correction, Z = trade cancel (if trade cancel messages are to be sent using this message)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionType {

    /**
     * New trade
     */
    NEW_TRADE('X'),

    /**
     * Trade correction
     */
    TRADE_CORRECTION('Y'),

    /**
     * Trade cancel (if trade cancel messages are to be sent using this message)
     */
    TRADE_CANCEL('Z');

    private static final TransactionType[] BY_WIRE = new TransactionType[256];

    static {
        for (TransactionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionType(char wire) {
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
    public static TransactionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
