package omi.flyweights.siac.opra.output.obi.v6_4_c.enums;

/**
 * Field is used to indicate the applicable trading session for a trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionIdentifier {

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION((short) 0),

    /**
     * Extended Trading Session
     */
    EXTENDED_TRADING_SESSION((short) 1);

    private static final TradingSessionIdentifier[] BY_WIRE = new TradingSessionIdentifier[256];

    static {
        for (TradingSessionIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionIdentifier(short wire) {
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
    public static TradingSessionIdentifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
