package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Identifies if the firm intends to clear the transaction. ESMA field for derivatives. Blank if not applicable.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionToBeCleared {

    /**
     * No
     */
    NO('0'),

    /**
     * Yes
     */
    YES('1');

    private static final TransactionToBeCleared[] BY_WIRE = new TransactionToBeCleared[256];

    static {
        for (TransactionToBeCleared value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionToBeCleared(char wire) {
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
    public static TransactionToBeCleared get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
