package omi.flyweights.euronext.optiq.streampro.sbe.v6_67.enums;

/**
 * bookState
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookState {

    /**
     * Inaccessible
     */
    INACCESSIBLE((short) 1),

    /**
     * Closed
     */
    CLOSED((short) 2),

    /**
     * Call
     */
    CALL((short) 3),

    /**
     * Uncrossing
     */
    UNCROSSING((short) 4),

    /**
     * Continuous
     */
    CONTINUOUS((short) 5),

    /**
     * Halted
     */
    HALTED((short) 6),

    /**
     * Continuous_Uncrossing
     */
    CONTINUOUS_UNCROSSING((short) 7),

    /**
     * Suspended
     */
    SUSPENDED((short) 8),

    /**
     * Reserved
     */
    RESERVED((short) 9),

    /**
     * Random_Uncrossing_Period
     */
    RANDOM_UNCROSSING_PERIOD((short) 10),

    /**
     * bookState
     */
    NO_VALUE((short) 255);

    private static final BookState[] BY_WIRE = new BookState[256];

    static {
        for (BookState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BookState(short wire) {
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
    public static BookState get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
