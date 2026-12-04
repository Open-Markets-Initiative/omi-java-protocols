package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

/**
 * The actual status of the series
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeriesStatus {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0),

    /**
     * both expired and not expired
     */
    ACTIVE((short) 1),

    /**
     * Suspended
     */
    SUSPENDED((short) 2),

    /**
     * Issued
     */
    ISSUED((short) 3),

    /**
     * Delisted
     */
    DELISTED((short) 4),

    /**
     * Suspended for trading and post-trade operations
     */
    LOCKED((short) 5);

    private static final SeriesStatus[] BY_WIRE = new SeriesStatus[256];

    static {
        for (SeriesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SeriesStatus(short wire) {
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
    public static SeriesStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
