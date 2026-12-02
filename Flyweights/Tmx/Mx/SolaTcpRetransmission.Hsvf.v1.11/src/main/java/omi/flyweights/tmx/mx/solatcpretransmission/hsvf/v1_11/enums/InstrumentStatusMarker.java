package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.enums;

/**
 * Indicates instrument status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStatusMarker {

    /**
     * Pre Opening Phase
     */
    PRE_OPENING_PHASE('Y'),

    /**
     * Opening Phase
     */
    OPENING_PHASE('O'),

    /**
     * Opened For Trading
     */
    OPENED_FOR_TRADING('T'),

    /**
     * Forbidden Phase
     */
    FORBIDDEN_PHASE('F'),

    /**
     * Intervention Before Opening
     */
    INTERVENTION_BEFORE_OPENING('E'),

    /**
     * Trading Halted
     */
    TRADING_HALTED('H'),

    /**
     * Reserved phase (goes into a state as pre-opening where orders can be sent, modified, or canceled)
     */
    RESERVED_PHASE('R'),

    /**
     * Suspended phase (goes into a state as pre-opening where orders can be sent, modified, or cancelled)
     */
    SUSPENDED_PHASE('S'),

    /**
     * Frozen. No longer in use.
     */
    FROZEN('Z'),

    /**
     * Surveillance Intervention phase (Consultation phase)
     */
    SURVEILLANCE_INTERVENTION_PHASE('A'),

    /**
     * End Of Day Inquiries Phase
     */
    END_OF_DAY_INQUIRIES_PHASE('C'),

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
