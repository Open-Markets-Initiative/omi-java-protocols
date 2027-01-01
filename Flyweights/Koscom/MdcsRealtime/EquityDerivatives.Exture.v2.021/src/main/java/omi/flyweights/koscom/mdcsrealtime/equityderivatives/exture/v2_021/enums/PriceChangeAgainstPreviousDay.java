package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 0: Mark Impossible 1:high limit 2:ascended 3:unchanged 4:low limit 5:declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceChangeAgainstPreviousDay {

    /**
     * Mark Impossible
     */
    MARK_IMPOSSIBLE('0'),

    /**
     * High Limit
     */
    HIGH_LIMIT('1'),

    /**
     * Ascended
     */
    ASCENDED('2'),

    /**
     * Unchanged
     */
    UNCHANGED('3'),

    /**
     * Low Limit
     */
    LOW_LIMIT('4'),

    /**
     * Declined
     */
    DECLINED('5');

    private static final PriceChangeAgainstPreviousDay[] BY_WIRE = new PriceChangeAgainstPreviousDay[256];

    static {
        for (PriceChangeAgainstPreviousDay value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceChangeAgainstPreviousDay(char wire) {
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
    public static PriceChangeAgainstPreviousDay get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
