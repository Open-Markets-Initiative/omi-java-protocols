package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_46.enums;

/**
 * Indicate whether the security is currently halted/suspended for trading. 'Resume' means the security is now available for trading.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SuspensionIndicator {

    /**
     * Trading Halt Or Suspend
     */
    TRADING_HALT_OR_SUSPEND((short) 2),

    /**
     * Resume
     */
    RESUME((short) 3);

    private static final SuspensionIndicator[] BY_WIRE = new SuspensionIndicator[256];

    static {
        for (SuspensionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SuspensionIndicator(short wire) {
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
    public static SuspensionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
