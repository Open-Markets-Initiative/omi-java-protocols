package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the TradingStyle values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStyle {

    /**
     * Regular
     */
    REGULAR((short) 1),

    /**
     * Trf Tac
     */
    TRF_TAC((short) 2),

    /**
     * Trf Tam
     */
    TRF_TAM((short) 3),

    /**
     * Moc
     */
    MOC((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradingStyle[] BY_WIRE = new TradingStyle[256];

    static {
        for (TradingStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingStyle(short wire) {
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
    public static TradingStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
