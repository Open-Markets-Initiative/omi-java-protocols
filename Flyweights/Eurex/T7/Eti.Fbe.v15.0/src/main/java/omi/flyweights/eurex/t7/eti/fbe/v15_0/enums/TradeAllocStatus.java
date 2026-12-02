package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

/**
 * Defines the TradeAllocStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeAllocStatus {

    /**
     * Pending
     */
    PENDING((short) 1),

    /**
     * Approved
     */
    APPROVED((short) 2),

    /**
     * Auto Approved
     */
    AUTO_APPROVED((short) 3),

    /**
     * Uploaded
     */
    UPLOADED((short) 4),

    /**
     * Canceled
     */
    CANCELED((short) 5),

    /**
     * Pending Reversal
     */
    PENDING_REVERSAL((short) 7),

    /**
     * Side Approved Reversal
     */
    APPROVED_REVERSAL((short) 8),

    /**
     * Reversed
     */
    REVERSED((short) 9),

    /**
     * Cancelled Reversal
     */
    CANCELLED_REVERSAL((short) 10),

    /**
     * Auto Approved Reversal
     */
    AUTO_APPROVED_REVERSAL((short) 11),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradeAllocStatus[] BY_WIRE = new TradeAllocStatus[256];

    static {
        for (TradeAllocStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeAllocStatus(short wire) {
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
    public static TradeAllocStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
