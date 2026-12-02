package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * throttleIndicator
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ThrottleIndicatorOptional {

    /**
     * NotThrottled
     */
    NOT_THROTTLED((byte) 0),

    /**
     * Throttled
     */
    THROTTLED((byte) 1),

    /**
     * throttleIndicator
     */
    NO_VALUE((byte) -128);

    private static final ThrottleIndicatorOptional[] BY_WIRE = new ThrottleIndicatorOptional[256];

    static {
        for (ThrottleIndicatorOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ThrottleIndicatorOptional(byte wire) {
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
    public static ThrottleIndicatorOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
