package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v28_2_1.enums;

/**
 * Algorithmic indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AlgorithmicIndicator {

    /**
     * Algorithmic Trade
     */
    ALGORITHMIC_TRADE('H'),

    /**
     * Not An Algorithmic Trade
     */
    NOT_AN_ALGORITHMIC_TRADE('-');

    private static final AlgorithmicIndicator[] BY_WIRE = new AlgorithmicIndicator[256];

    static {
        for (AlgorithmicIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AlgorithmicIndicator(char wire) {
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
    public static AlgorithmicIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
