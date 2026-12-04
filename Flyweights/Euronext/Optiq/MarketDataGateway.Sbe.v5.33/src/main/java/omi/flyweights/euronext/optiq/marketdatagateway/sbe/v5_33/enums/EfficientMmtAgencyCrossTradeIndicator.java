package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_33.enums;

/**
 * efficientMMTAgencyCrossTradeIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtAgencyCrossTradeIndicator {

    /**
     * ACTX
     */
    ACTX('X'),

    /**
     * No_Agency_Cross_Trade
     */
    NO_AGENCY_CROSS_TRADE('-'),

    /**
     * efficientMMTAgencyCrossTradeIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtAgencyCrossTradeIndicator[] BY_WIRE = new EfficientMmtAgencyCrossTradeIndicator[256];

    static {
        for (EfficientMmtAgencyCrossTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtAgencyCrossTradeIndicator(char wire) {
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
    public static EfficientMmtAgencyCrossTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
