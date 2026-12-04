package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Indicates kill-switch blocking status.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BlockedByKillSwitchIndicator {

    /**
     * Not Blocked by Kill Switch
     */
    NOT_BLOCKED_BY_KILL_SWITCH((short) 0),

    /**
     * Blocked by Kill Switch
     */
    BLOCKED_BY_KILL_SWITCH((short) 1);

    private static final BlockedByKillSwitchIndicator[] BY_WIRE = new BlockedByKillSwitchIndicator[256];

    static {
        for (BlockedByKillSwitchIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BlockedByKillSwitchIndicator(short wire) {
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
    public static BlockedByKillSwitchIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
