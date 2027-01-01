package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_71.enums;

/**
 * tradingPhase
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPhase {

    /**
     * UDUC
     */
    UDUC((short) 1),

    /**
     * SOAU
     */
    SOAU((short) 2),

    /**
     * SCAU
     */
    SCAU((short) 3),

    /**
     * SIAU
     */
    SIAU((short) 4),

    /**
     * UAUC
     */
    UAUC((short) 5),

    /**
     * ODAU
     */
    ODAU((short) 6),

    /**
     * CONT
     */
    CONT((short) 7),

    /**
     * MACT
     */
    MACT((short) 8),

    /**
     * OMST
     */
    OMST((short) 9),

    /**
     * OTHR
     */
    OTHR((short) 10),

    /**
     * COTR
     */
    COTR((short) 11),

    /**
     * OTSP
     */
    OTSP((short) 12),

    /**
     * CLSD
     */
    CLSD((short) 13),

    /**
     * tradingPhase
     */
    NO_VALUE((short) 255);

    private static final TradingPhase[] BY_WIRE = new TradingPhase[256];

    static {
        for (TradingPhase value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingPhase(short wire) {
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
    public static TradingPhase get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
