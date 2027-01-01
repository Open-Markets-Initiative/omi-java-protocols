package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * LimitResetIntervalResolution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitResetIntervalResolution {

    /**
     * Second
     */
    SECOND('s'),

    /**
     * Minute
     */
    MINUTE('m'),

    /**
     * Hour
     */
    HOUR('h'),

    /**
     * Day
     */
    DAY('d'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * LimitResetIntervalResolution
     */
    NO_VALUE('0');

    private static final LimitResetIntervalResolution[] BY_WIRE = new LimitResetIntervalResolution[256];

    static {
        for (LimitResetIntervalResolution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitResetIntervalResolution(char wire) {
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
    public static LimitResetIntervalResolution get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
