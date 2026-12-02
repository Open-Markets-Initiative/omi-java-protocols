package omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.enums;

/**
 * For tag 827-ExpirationCycle=2, instrument expires as indicated in market data Security Definition (tag 35-MsgType=d) repeating block: Tag 865-EventType=7 (Last Eligible Trade Date) Tag 1145-EventTime
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExpirationCycle {

    /**
     * For tag 827-ExpirationCycle=2, instrument expires as indicated in market data Security Definition (tag 35-MsgType=d) repeating block: Tag 865-EventType=7 (Last Eligible Trade Date) Tag 1145-EventTime
     */
    NO_VALUE((short) 255),

    /**
     * Expire On Trading Session Close
     */
    EXPIRE_ON_TRADING_SESSION_CLOSE((short) 0),

    /**
     * Expiration at given date
     */
    EXPIRATIONATGIVENDATE((short) 2);

    private static final ExpirationCycle[] BY_WIRE = new ExpirationCycle[256];

    static {
        for (ExpirationCycle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExpirationCycle(short wire) {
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
    public static ExpirationCycle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
