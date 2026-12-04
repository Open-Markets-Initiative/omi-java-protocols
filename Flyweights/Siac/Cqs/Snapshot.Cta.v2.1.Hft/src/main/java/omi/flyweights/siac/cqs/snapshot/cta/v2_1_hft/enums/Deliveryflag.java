package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Used to identify all messages associated with a specific Snapshot request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Deliveryflag {

    /**
     * First Block of Snapshot sequence
     */
    FIRST_BLOCK((short) 1),

    /**
     * Intermediate Block of Snapshot sequence
     */
    INTERMEDIATE_BLOCK((short) 2),

    /**
     * Last Block of Snapshot sequence
     */
    LAST_BLOCK((short) 3),

    /**
     * Only one Block in Snapshot sequence
     */
    ONLY_ONE_BLOCK((short) 4);

    private static final Deliveryflag[] BY_WIRE = new Deliveryflag[256];

    static {
        for (Deliveryflag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Deliveryflag(short wire) {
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
    public static Deliveryflag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
