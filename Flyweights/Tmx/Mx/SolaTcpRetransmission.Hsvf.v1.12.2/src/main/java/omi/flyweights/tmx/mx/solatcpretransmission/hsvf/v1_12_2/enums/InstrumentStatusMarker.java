package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums;

/**
 * Defines the InstrumentStatusMarker values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatusMarker {

    /**
     * Preopening
     */
    PREOPENING('Y'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('T'),

    /**
     * Forbidden
     */
    FORBIDDEN('F'),

    /**
     * Intervention Before Opening
     */
    INTERVENTION_BEFORE_OPENING('E'),

    /**
     * Halted Trading
     */
    HALTED_TRADING('H'),

    /**
     * Reserved (goes into a state as pre-opening where orders can be sent, modified, or canceled)
     */
    RESERVED('R'),

    /**
     * Suspended (goes into a state as pre-opening where orders can be sent, modified, or cancelled)
     */
    SUSPENDED('S'),

    /**
     * Surveillance intervention (Consultation phase)
     */
    SURVEILLANCE_INTERVENTION('A'),

    /**
     * Endof Day Inquiries
     */
    ENDOF_DAY_INQUIRIES('C'),

    /**
     * If Not Used
     */
    IF_NOT_USED(' ');

    private static final InstrumentStatusMarker[] BY_WIRE = new InstrumentStatusMarker[256];

    static {
        for (InstrumentStatusMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentStatusMarker(char wire) {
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
    public static InstrumentStatusMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
