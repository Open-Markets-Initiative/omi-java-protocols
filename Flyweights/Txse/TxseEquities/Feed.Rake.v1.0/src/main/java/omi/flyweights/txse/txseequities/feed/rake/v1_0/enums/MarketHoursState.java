package omi.flyweights.txse.txseequities.feed.rake.v1_0.enums;

/**
 * Enum MarketHoursState. Current phase of the market trading day.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MarketHoursState {

    /**
     * Markets are closed before trading hours.
     */
    CLOSED_BEFORE_HOURS((byte) 0),

    /**
     * Early trading session is active (pre-market).
     */
    EARLY_SESSION((byte) 1),

    /**
     * Regular trading session is active.
     */
    REGULAR_SESSION((byte) 2),

    /**
     * After-hours trading session is active (post-market).
     */
    AFTER_HOURS_SESSION((byte) 3),

    /**
     * Markets are closed after trading hours.
     */
    CLOSED_AFTER_HOURS((byte) 4);

    private static final MarketHoursState[] BY_WIRE = new MarketHoursState[256];

    static {
        for (MarketHoursState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MarketHoursState(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketHoursState get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
