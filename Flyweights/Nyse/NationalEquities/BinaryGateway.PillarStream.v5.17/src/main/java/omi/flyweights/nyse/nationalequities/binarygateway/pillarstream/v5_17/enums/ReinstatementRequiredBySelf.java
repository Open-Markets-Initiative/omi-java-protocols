package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Indicates whether reinstatement approval is required from the receiving risk user.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReinstatementRequiredBySelf {

    /**
     * Reinstatement approval from self is not required
     */
    NOT_REQUIRED((short) 0),

    /**
     * Reinstatement approval from self is required
     */
    REQUIRED((short) 1);

    private static final ReinstatementRequiredBySelf[] BY_WIRE = new ReinstatementRequiredBySelf[256];

    static {
        for (ReinstatementRequiredBySelf value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReinstatementRequiredBySelf(short wire) {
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
    public static ReinstatementRequiredBySelf get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
