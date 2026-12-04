package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

/**
 * Trade capture type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCaptureType {

    /**
     * Large in Scale (LS)
     */
    LARGE_IN_SCALE((short) 1),

    /**
     * Negotiated Benchmark Cross (NBC)
     */
    NEGOTIATED_BENCHMARK_CROSS((short) 3),

    /**
     * Matched Principal (MP)
     */
    MATCHED_PRINCIPAL((short) 5);

    private static final TradeCaptureType[] BY_WIRE = new TradeCaptureType[256];

    static {
        for (TradeCaptureType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeCaptureType(short wire) {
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
    public static TradeCaptureType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
