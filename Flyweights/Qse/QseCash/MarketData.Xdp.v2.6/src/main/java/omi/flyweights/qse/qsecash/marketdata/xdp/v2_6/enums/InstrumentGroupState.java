package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * For NSC traded instrument-groups only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentGroupState {

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Beginning Of Day Consultation
     */
    BEGINNING_OF_DAY_CONSULTATION('C'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Market Session
     */
    MARKET_SESSION('S'),

    /**
     * Trading At Last
     */
    TRADING_AT_LAST('R'),

    /**
     * Surveillance Intervention
     */
    SURVEILLANCE_INTERVENTION('N'),

    /**
     * End Of Day Inquiry
     */
    END_OF_DAY_INQUIRY('F'),

    /**
     * Interrupted
     */
    INTERRUPTED('Z'),

    /**
     * Forbidden
     */
    FORBIDDEN('I');

    private static final InstrumentGroupState[] BY_WIRE = new InstrumentGroupState[256];

    static {
        for (InstrumentGroupState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentGroupState(char wire) {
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
    public static InstrumentGroupState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
