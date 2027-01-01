package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums;

/**
 * +' : up ' ' : steady '-' : down.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeFromPreviousDaySign {

    /**
     * Up
     */
    UP('+'),

    /**
     * Steady
     */
    STEADY(' '),

    /**
     * Down
     */
    DOWN('-');

    private static final ChangeFromPreviousDaySign[] BY_WIRE = new ChangeFromPreviousDaySign[256];

    static {
        for (ChangeFromPreviousDaySign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ChangeFromPreviousDaySign(char wire) {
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
    public static ChangeFromPreviousDaySign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
