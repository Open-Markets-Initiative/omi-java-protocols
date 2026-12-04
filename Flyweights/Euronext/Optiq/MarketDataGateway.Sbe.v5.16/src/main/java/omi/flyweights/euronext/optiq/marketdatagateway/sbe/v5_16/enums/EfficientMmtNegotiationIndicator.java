package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

/**
 * efficientMMTNegotiationIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtNegotiationIndicator {

    /**
     * NLIQ
     */
    NLIQ('1'),

    /**
     * OILQ
     */
    OILQ('2'),

    /**
     * PRIC
     */
    PRIC('3'),

    /**
     * ILQD
     */
    ILQD('4'),

    /**
     * SIZE
     */
    SIZE('5'),

    /**
     * ILQD_SIZE
     */
    ILQD_SIZE('6'),

    /**
     * Negotiated_Trade
     */
    NEGOTIATED_TRADE('N'),

    /**
     * No_Negotiated_Trade
     */
    NO_NEGOTIATED_TRADE('-'),

    /**
     * efficientMMTNegotiationIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtNegotiationIndicator[] BY_WIRE = new EfficientMmtNegotiationIndicator[256];

    static {
        for (EfficientMmtNegotiationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtNegotiationIndicator(char wire) {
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
    public static EfficientMmtNegotiationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
