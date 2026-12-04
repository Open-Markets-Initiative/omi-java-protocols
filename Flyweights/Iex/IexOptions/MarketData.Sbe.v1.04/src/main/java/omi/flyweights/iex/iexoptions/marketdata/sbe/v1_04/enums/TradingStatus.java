package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * tradingStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Halted
     */
    HALTED((byte) 0),

    /**
     * PreOpening
     */
    PRE_OPENING((byte) 1),

    /**
     * OpeningProcess
     */
    OPENING_PROCESS((byte) 2),

    /**
     * ContinuousTrading
     */
    CONTINUOUS_TRADING((byte) 3),

    /**
     * ReOpeningProcess
     */
    RE_OPENING_PROCESS((byte) 4),

    /**
     * Suspended
     */
    SUSPENDED((byte) 5),

    /**
     * Queueing
     */
    QUEUEING((byte) 6);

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
