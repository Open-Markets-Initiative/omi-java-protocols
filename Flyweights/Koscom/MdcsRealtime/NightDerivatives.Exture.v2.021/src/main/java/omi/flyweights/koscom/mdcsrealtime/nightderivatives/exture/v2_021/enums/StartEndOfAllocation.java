package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * 1: Start of Allocation 2: End of Allocation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StartEndOfAllocation {

    /**
     * Start Of Allocation
     */
    START_OF_ALLOCATION('1'),

    /**
     * End Of Allocation
     */
    END_OF_ALLOCATION('2');

    private static final StartEndOfAllocation[] BY_WIRE = new StartEndOfAllocation[256];

    static {
        for (StartEndOfAllocation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StartEndOfAllocation(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StartEndOfAllocation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
