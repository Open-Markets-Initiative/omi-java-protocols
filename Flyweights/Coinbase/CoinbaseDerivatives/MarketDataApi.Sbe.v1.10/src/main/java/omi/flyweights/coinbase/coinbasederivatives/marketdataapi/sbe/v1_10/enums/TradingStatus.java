package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * tradingStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * PRE_OPEN
     */
    PRE_OPEN((byte) 0),

    /**
     * OPEN
     */
    OPEN((byte) 1),

    /**
     * HALT
     */
    HALT((byte) 2),

    /**
     * PAUSE
     */
    PAUSE((byte) 3),

    /**
     * CLOSE
     */
    CLOSE((byte) 4),

    /**
     * PRE_OPEN_NO_CANCEL
     */
    PRE_OPEN_NO_CANCEL((byte) 5),

    /**
     * EXPIRED
     */
    EXPIRED((byte) 6);

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TradingStatus(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
