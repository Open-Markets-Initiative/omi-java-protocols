package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * System type, naming the market and the trading session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SystemType {

    /**
     * Options Regular Market Hours
     */
    OPTIONS_REGULAR_MARKET_HOURS((short) 10),

    /**
     * Futures Regular Market Hours
     */
    FUTURES_REGULAR_MARKET_HOURS((short) 20),

    /**
     * Options After Market Hours
     */
    OPTIONS_AFTER_MARKET_HOURS((short) 11),

    /**
     * Futures After Market Hours
     */
    FUTURES_AFTER_MARKET_HOURS((short) 21);

    private static final SystemType[] BY_WIRE = new SystemType[256];

    static {
        for (SystemType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SystemType(short wire) {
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
    public static SystemType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
