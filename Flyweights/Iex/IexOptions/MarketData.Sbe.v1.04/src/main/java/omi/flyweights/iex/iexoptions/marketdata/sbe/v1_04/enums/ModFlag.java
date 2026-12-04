package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * modFlag
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ModFlag {

    /**
     * ResetPriority
     */
    RESET_PRIORITY((byte) 0),

    /**
     * MaintainPriority
     */
    MAINTAIN_PRIORITY((byte) 1);

    private static final ModFlag[] BY_WIRE = new ModFlag[256];

    static {
        for (ModFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ModFlag(byte wire) {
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
    public static ModFlag get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
