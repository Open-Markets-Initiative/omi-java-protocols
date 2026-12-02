package omi.flyweights.nyse.nysebonds.trades.abp.v1_07_a.enums;

/**
 * The trading platform that produced this trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemCode {

    /**
     * Bonds Trading Platform
     */
    BONDS_TRADING_PLATFORM('F');

    private static final SystemCode[] BY_WIRE = new SystemCode[256];

    static {
        for (SystemCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SystemCode(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SystemCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
