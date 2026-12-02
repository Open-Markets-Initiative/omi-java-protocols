package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * blockedByBreachIndicator
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum BlockedByBreachIndicator {

    /**
     * NotBlocked
     */
    NOT_BLOCKED((byte) 0),

    /**
     * Blocked
     */
    BLOCKED((byte) 1),

    /**
     * blockedByBreachIndicator
     */
    NO_VALUE((byte) -128);

    private static final BlockedByBreachIndicator[] BY_WIRE = new BlockedByBreachIndicator[256];

    static {
        for (BlockedByBreachIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    BlockedByBreachIndicator(byte wire) {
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
    public static BlockedByBreachIndicator get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
