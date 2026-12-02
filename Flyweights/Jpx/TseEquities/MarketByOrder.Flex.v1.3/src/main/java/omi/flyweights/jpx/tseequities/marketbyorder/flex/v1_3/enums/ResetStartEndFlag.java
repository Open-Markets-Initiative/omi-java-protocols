package omi.flyweights.jpx.tseequities.marketbyorder.flex.v1_3.enums;

/**
 * When TSE needs to reset all distributed data, this indicates the start or end of the process
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResetStartEndFlag {

    /**
     * Start Of Reset Dissemination
     */
    START_OF_RESET_DISSEMINATION((short) 1),

    /**
     * End Of Reset Dissemination
     */
    END_OF_RESET_DISSEMINATION((short) 2);

    private static final ResetStartEndFlag[] BY_WIRE = new ResetStartEndFlag[256];

    static {
        for (ResetStartEndFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResetStartEndFlag(short wire) {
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
    public static ResetStartEndFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
