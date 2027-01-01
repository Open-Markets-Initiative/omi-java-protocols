package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * +: up -: down space: steadiness.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComparedToPreviousDayType {

    /**
     * Up
     */
    UP('+'),

    /**
     * Steadiness
     */
    STEADINESS(' '),

    /**
     * Down
     */
    DOWN('-');

    private static final ComparedToPreviousDayType[] BY_WIRE = new ComparedToPreviousDayType[256];

    static {
        for (ComparedToPreviousDayType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ComparedToPreviousDayType(char wire) {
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
    public static ComparedToPreviousDayType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
