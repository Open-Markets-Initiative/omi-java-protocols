package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * Indicates the reason of the summary message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Start Of Day
     */
    START_OF_DAY('S'),

    /**
     * End Of Day
     */
    END_OF_DAY('E'),

    /**
     * Instrument New Or Update
     */
    INSTRUMENT_NEW_OR_UPDATE('U'),

    /**
     * Trade Cancellation
     */
    TRADE_CANCELLATION('C');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
