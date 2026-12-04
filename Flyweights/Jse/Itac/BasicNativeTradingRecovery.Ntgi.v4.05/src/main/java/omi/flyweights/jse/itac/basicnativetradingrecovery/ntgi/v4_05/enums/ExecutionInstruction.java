package omi.flyweights.jse.itac.basicnativetradingrecovery.ntgi.v4_05.enums;

/**
 * Whether the order is included in the end of day volume auction uncross
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionInstruction {

    /**
     * None
     */
    NONE((byte) 0),

    /**
     * Include In Eod Volume Auction Uncross
     */
    INCLUDE_IN_EOD_VOLUME_AUCTION_UNCROSS((byte) 2);

    private static final ExecutionInstruction[] BY_WIRE = new ExecutionInstruction[256];

    static {
        for (ExecutionInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExecutionInstruction(byte wire) {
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
    public static ExecutionInstruction get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
