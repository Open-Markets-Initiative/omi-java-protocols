package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * The current trading state
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityTradingStatus {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Paused
     */
    PAUSED('P'),

    /**
     * Quoting
     */
    QUOTING('Q'),

    /**
     * Trading
     */
    TRADING('T');

    private static final SecurityTradingStatus[] BY_WIRE = new SecurityTradingStatus[256];

    static {
        for (SecurityTradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityTradingStatus(char wire) {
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
    public static SecurityTradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
