package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Timetable Control Type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimetableControlType {

    /**
     * Automatic The Default Trading Schedule
     */
    AUTOMATIC_THE_DEFAULT_TRADING_SCHEDULE('A'),

    /**
     * Manual A Temporary Trading Schedule
     */
    MANUAL_A_TEMPORARY_TRADING_SCHEDULE('M');

    private static final TimetableControlType[] BY_WIRE = new TimetableControlType[256];

    static {
        for (TimetableControlType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimetableControlType(char wire) {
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
    public static TimetableControlType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
