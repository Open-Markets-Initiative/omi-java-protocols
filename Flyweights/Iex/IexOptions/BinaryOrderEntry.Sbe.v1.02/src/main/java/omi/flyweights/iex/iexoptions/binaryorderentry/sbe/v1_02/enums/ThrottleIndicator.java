package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * throttleIndicator
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ThrottleIndicator {

    /**
     * NotThrottled
     */
    NOT_THROTTLED((byte) 0),

    /**
     * Throttled
     */
    THROTTLED((byte) 1);

    private static final ThrottleIndicator[] BY_WIRE = new ThrottleIndicator[256];

    static {
        for (ThrottleIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ThrottleIndicator(byte wire) {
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
    public static ThrottleIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
