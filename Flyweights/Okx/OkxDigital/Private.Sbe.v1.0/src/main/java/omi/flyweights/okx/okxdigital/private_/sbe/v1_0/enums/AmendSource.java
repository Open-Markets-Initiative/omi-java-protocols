package omi.flyweights.okx.okxdigital.private_.sbe.v1_0.enums;

/**
 * amendSource
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AmendSource {

    /**
     * USER_AMENDMENT
     */
    USER_AMENDMENT((byte) 1),

    /**
     * USER_AMENDMENT_REDUCE_ONLY_ADJUSTED
     */
    USER_AMENDMENT_REDUCE_ONLY_ADJUSTED((byte) 2),

    /**
     * SYSTEM_REDUCE_ONLY_ADJUSTMENT
     */
    SYSTEM_REDUCE_ONLY_ADJUSTMENT((byte) 4),

    /**
     * OPTION_PX_FOLLOW_UP_AMENDMENT
     */
    OPTION_PX_FOLLOW_UP_AMENDMENT((byte) 5),

    /**
     * amendSource
     */
    NO_VALUE((byte) -128);

    private static final AmendSource[] BY_WIRE = new AmendSource[256];

    static {
        for (AmendSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AmendSource(byte wire) {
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
    public static AmendSource get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
