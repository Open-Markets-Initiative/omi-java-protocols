package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Indicates whether reinstatement approval is required from other risk users.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReinstatementRequiredByOther {

    /**
     * Reinstatement approval from other risk users is not required
     */
    NOT_REQUIRED((short) 0),

    /**
     * Reinstatement approval from other risk users is required
     */
    REQUIRED((short) 1);

    private static final ReinstatementRequiredByOther[] BY_WIRE = new ReinstatementRequiredByOther[256];

    static {
        for (ReinstatementRequiredByOther value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReinstatementRequiredByOther(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ReinstatementRequiredByOther get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
