package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums;

/**
 * efficientMMTDuplicativeIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtDuplicativeIndicator {

    /**
     * DUPL
     */
    DUPL('1'),

    /**
     * Unique_Trade_Report
     */
    UNIQUE_TRADE_REPORT('-'),

    /**
     * efficientMMTDuplicativeIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtDuplicativeIndicator[] BY_WIRE = new EfficientMmtDuplicativeIndicator[256];

    static {
        for (EfficientMmtDuplicativeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtDuplicativeIndicator(char wire) {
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
    public static EfficientMmtDuplicativeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
