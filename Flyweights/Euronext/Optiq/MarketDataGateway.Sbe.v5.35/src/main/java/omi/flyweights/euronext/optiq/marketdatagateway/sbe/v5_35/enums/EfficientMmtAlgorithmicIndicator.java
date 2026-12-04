package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_35.enums;

/**
 * efficientMMTAlgorithmicIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtAlgorithmicIndicator {

    /**
     * ALGO
     */
    ALGO('H'),

    /**
     * No_Algorithmic_Trade
     */
    NO_ALGORITHMIC_TRADE('-'),

    /**
     * efficientMMTAlgorithmicIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtAlgorithmicIndicator[] BY_WIRE = new EfficientMmtAlgorithmicIndicator[256];

    static {
        for (EfficientMmtAlgorithmicIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtAlgorithmicIndicator(char wire) {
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
    public static EfficientMmtAlgorithmicIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
