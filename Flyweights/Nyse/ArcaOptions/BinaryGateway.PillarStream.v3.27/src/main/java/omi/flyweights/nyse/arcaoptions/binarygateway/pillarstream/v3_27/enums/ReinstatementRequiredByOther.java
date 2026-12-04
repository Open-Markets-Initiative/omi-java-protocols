package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Indicates whether other Risk User approval is required.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReinstatementRequiredByOther {

    /**
     * Not Required
     */
    NOT_REQUIRED((short) 0),

    /**
     * Required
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
