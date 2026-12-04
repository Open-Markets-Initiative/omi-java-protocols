package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Mode of index dissemination
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexPublicationSchedule {

    /**
     * Index is quoted in determined time intervals
     */
    CONTINUOUS((short) 1),

    /**
     * Index is quoted on determined hours
     */
    FIXING((short) 2),

    /**
     * Index is quoted on closing
     */
    CLOSING((short) 3);

    private static final IndexPublicationSchedule[] BY_WIRE = new IndexPublicationSchedule[256];

    static {
        for (IndexPublicationSchedule value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IndexPublicationSchedule(short wire) {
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
    public static IndexPublicationSchedule get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
