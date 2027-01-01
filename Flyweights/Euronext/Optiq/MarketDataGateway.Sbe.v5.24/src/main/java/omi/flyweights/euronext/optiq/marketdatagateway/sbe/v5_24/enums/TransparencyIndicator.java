package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.enums;

/**
 * transparencyIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransparencyIndicator {

    /**
     * LitRegular_Trade
     */
    LIT_REGULAR_TRADE((short) 0),

    /**
     * Dark_Trade_and_Immediate_Publication
     */
    DARK_TRADE_AND_IMMEDIATE_PUBLICATION((short) 1),

    /**
     * Dark_Trade_and_Deferred_Publication
     */
    DARK_TRADE_AND_DEFERRED_PUBLICATION((short) 2),

    /**
     * transparencyIndicator
     */
    NO_VALUE((short) 255);

    private static final TransparencyIndicator[] BY_WIRE = new TransparencyIndicator[256];

    static {
        for (TransparencyIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TransparencyIndicator(short wire) {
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
    public static TransparencyIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
