package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * waiverIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WaiverIndicator {

    /**
     * Large In Scale (LIS): Off-exchange trade (except EFP) greater than or equal to LIS
     */
    LRGS((short) 1),

    /**
     * Above specified size: Off-exchange trade (except EFP) less than LIS
     */
    SIZE((short) 2),

    /**
     * = Illiquid instrument
     */
    ILQD((short) 3),

    /**
     * waiverIndicator
     */
    NO_VALUE((short) 255);

    private static final WaiverIndicator[] BY_WIRE = new WaiverIndicator[256];

    static {
        for (WaiverIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    WaiverIndicator(short wire) {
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
    public static WaiverIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
