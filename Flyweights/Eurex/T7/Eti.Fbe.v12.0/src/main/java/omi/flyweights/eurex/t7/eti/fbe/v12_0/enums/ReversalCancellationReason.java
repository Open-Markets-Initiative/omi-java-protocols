package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

/**
 * Defines the ReversalCancellationReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReversalCancellationReason {

    /**
     * TES Activity State Change
     */
    TAS_CHANGE((short) 1),

    /**
     * Instrument Expiration
     */
    INTRADAY_EXPIRATION((short) 2),

    /**
     * Instrument Deletion
     */
    INSTRUMENT_DELETION((short) 3),

    /**
     * Instrument Suspension
     */
    INSTRUMENT_SUSPENSION((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ReversalCancellationReason[] BY_WIRE = new ReversalCancellationReason[256];

    static {
        for (ReversalCancellationReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReversalCancellationReason(short wire) {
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
    public static ReversalCancellationReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
