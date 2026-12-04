package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums;

/**
 * TradSesEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesEvent {

    /**
     * SessionDataReady
     */
    SESSION_DATA_READY((short) 101),

    /**
     * ClearingStarted
     */
    CLEARING_STARTED((short) 105),

    /**
     * ExtensionOfLimitsFinished
     */
    EXTENSION_OF_LIMITS_FINISHED((short) 106),

    /**
     * BrokerRecalcFinished
     */
    BROKER_RECALC_FINISHED((short) 108),

    /**
     * AuctionFinished
     */
    AUCTION_FINISHED((short) 122),

    /**
     * AuctionCollectOrderStarted
     */
    AUCTION_COLLECT_ORDER_STARTED((short) 123),

    /**
     * AuctionCollectOrderFinished
     */
    AUCTION_COLLECT_ORDER_FINISHED((short) 124);

    private static final TradSesEvent[] BY_WIRE = new TradSesEvent[256];

    static {
        for (TradSesEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradSesEvent(short wire) {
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
    public static TradSesEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
