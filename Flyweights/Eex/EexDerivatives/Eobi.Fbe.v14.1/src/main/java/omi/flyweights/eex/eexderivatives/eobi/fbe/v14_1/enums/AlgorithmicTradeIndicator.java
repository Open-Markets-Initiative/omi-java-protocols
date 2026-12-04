package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the AlgorithmicTradeIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AlgorithmicTradeIndicator {

    /**
     * Algorithmic Trade
     */
    ALGORITHMIC_TRADE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final AlgorithmicTradeIndicator[] BY_WIRE = new AlgorithmicTradeIndicator[256];

    static {
        for (AlgorithmicTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AlgorithmicTradeIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AlgorithmicTradeIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
