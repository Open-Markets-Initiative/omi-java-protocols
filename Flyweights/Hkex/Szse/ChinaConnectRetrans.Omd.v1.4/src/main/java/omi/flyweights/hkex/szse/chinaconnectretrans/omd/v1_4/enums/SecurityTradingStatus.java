package omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.enums;

/**
 * Identifies the trading status of a security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Trading Halt
     */
    TRADING_HALT((short) 2),

    /**
     * Resume
     */
    RESUME((short) 3);

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityTradingStatus(short wire) {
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
    public static SecurityTradingStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
