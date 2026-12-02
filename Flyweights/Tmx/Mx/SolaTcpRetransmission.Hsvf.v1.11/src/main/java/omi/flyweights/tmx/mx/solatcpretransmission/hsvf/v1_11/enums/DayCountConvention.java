package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums;

/**
 * Convention used in the swap future contract settlement price calculations:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DayCountConvention {

    /**
     * Act 365
     */
    ACT_365('A'),

    /**
     * Act 360
     */
    ACT_360('B'),

    /**
     * Thirty 360
     */
    THIRTY_360('C');

    private static final DayCountConvention[] BY_WIRE = new DayCountConvention[256];

    static {
        for (DayCountConvention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DayCountConvention(char wire) {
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
    public static DayCountConvention get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
