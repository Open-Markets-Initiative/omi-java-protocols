package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * execRestatementReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * REPRICED
     */
    REPRICED((short) 3),

    /**
     * OTHER
     */
    OTHER((short) 99),

    /**
     * execRestatementReason
     */
    NO_VALUE((short) 255);

    private static final ExecRestatementReason[] BY_WIRE = new ExecRestatementReason[256];

    static {
        for (ExecRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecRestatementReason(short wire) {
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
    public static ExecRestatementReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
