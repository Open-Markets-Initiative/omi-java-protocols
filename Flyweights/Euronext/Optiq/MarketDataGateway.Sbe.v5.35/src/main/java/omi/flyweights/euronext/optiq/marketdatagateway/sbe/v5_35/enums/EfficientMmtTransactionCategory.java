package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_35.enums;

/**
 * efficientMMTTransactionCategory
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtTransactionCategory {

    /**
     * Dark_Trade
     */
    DARK_TRADE('D'),

    /**
     * RPRI
     */
    RPRI('R'),

    /**
     * XFPH
     */
    XFPH('Y'),

    /**
     * TPAC
     */
    TPAC('Z'),

    /**
     * None_apply
     */
    NONE_APPLY('-'),

    /**
     * efficientMMTTransactionCategory
     */
    NO_VALUE('0');

    private static final EfficientMmtTransactionCategory[] BY_WIRE = new EfficientMmtTransactionCategory[256];

    static {
        for (EfficientMmtTransactionCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtTransactionCategory(char wire) {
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
    public static EfficientMmtTransactionCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
