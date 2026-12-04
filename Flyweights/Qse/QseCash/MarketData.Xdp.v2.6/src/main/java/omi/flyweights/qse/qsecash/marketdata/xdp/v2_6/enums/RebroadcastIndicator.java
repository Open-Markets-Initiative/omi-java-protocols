package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RebroadcastIndicator {

    /**
     * Current Day
     */
    CURRENT_DAY('0'),

    /**
     * Previous Day
     */
    PREVIOUS_DAY('1');

    private static final RebroadcastIndicator[] BY_WIRE = new RebroadcastIndicator[256];

    static {
        for (RebroadcastIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RebroadcastIndicator(char wire) {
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
    public static RebroadcastIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
