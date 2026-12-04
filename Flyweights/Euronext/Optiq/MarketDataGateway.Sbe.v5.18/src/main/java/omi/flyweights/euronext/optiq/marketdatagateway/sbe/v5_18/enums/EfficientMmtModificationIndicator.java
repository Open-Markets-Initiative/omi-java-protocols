package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums;

/**
 * efficientMMTModificationIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtModificationIndicator {

    /**
     * AMND
     */
    AMND('A'),

    /**
     * CANC
     */
    CANC('C'),

    /**
     * New_Trade
     */
    NEW_TRADE('-'),

    /**
     * efficientMMTModificationIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtModificationIndicator[] BY_WIRE = new EfficientMmtModificationIndicator[256];

    static {
        for (EfficientMmtModificationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtModificationIndicator(char wire) {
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
    public static EfficientMmtModificationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
