package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Calendar exception type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CalendarExceptionType {

    /**
     * The day is closed for trading
     */
    CLOSED((short) 1),

    /**
     * The day is open for trading
     */
    OPEN((short) 2);

    private static final CalendarExceptionType[] BY_WIRE = new CalendarExceptionType[256];

    static {
        for (CalendarExceptionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CalendarExceptionType(short wire) {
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
    public static CalendarExceptionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
