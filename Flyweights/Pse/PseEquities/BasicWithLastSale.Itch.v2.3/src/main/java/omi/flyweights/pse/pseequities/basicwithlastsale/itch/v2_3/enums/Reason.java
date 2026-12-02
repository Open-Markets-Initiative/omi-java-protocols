package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

/**
 * Refer to reason in table below.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Normal Trading
     */
    NORMAL_TRADING('N'),

    /**
     * Suspended By Market Control
     */
    SUSPENDED_BY_MARKET_CONTROL('S'),

    /**
     * Frozen due to circuit breaker (dynamic limit)
     */
    FROZEN_DUE_TO_CIRCUIT_BREAKER('F'),

    /**
     * Halted (intraday auction)
     */
    HALTED('H');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
