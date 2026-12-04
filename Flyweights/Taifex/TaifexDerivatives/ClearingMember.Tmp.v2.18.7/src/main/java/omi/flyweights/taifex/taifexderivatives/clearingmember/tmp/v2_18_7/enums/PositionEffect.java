package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Open/offset code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PositionEffect {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * Daytrade
     */
    DAYTRADE('D'),

    /**
     * Open And Specified Position Offsets
     */
    OPEN_AND_SPECIFIED_POSITION_OFFSETS('A'),

    /**
     * Offset By Fcm
     */
    OFFSET_BY_FCM('7'),

    /**
     * Market Maker Quote
     */
    MARKET_MAKER_QUOTE('9');

    private static final PositionEffect[] BY_WIRE = new PositionEffect[256];

    static {
        for (PositionEffect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PositionEffect(char wire) {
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
    public static PositionEffect get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
