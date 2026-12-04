package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Code indicating the event that caused a change in the instrument state
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActionAffectingState {

    /**
     * Trading On The Instrument At The Opening Sent Before O
     */
    TRADING_ON_THE_INSTRUMENT_AT_THE_OPENING_SENT_BEFORE_O('C'),

    /**
     * Cancelled Programmed Opening
     */
    CANCELLED_PROGRAMMED_OPENING('D'),

    /**
     * Instrument Halted Independently From Its Class
     */
    INSTRUMENT_HALTED_INDEPENDENTLY_FROM_ITS_CLASS('M'),

    /**
     * Instrument Is Being Initialized Beginning Of The Trading Day
     */
    INSTRUMENT_IS_BEING_INITIALIZED_BEGINNING_OF_THE_TRADING_DAY('N'),

    /**
     * Instrument Opened
     */
    INSTRUMENT_OPENED('O'),

    /**
     * Deferred Programmed Opening
     */
    DEFERRED_PROGRAMMED_OPENING('P'),

    /**
     * Automatic Halting At The Class Auction
     */
    AUTOMATIC_HALTING_AT_THE_CLASS_AUCTION('R'),

    /**
     * Beginning Of A One Side Only Period
     */
    BEGINNING_OF_A_ONE_SIDE_ONLY_PERIOD('Y'),

    /**
     * End Of A One Side Only Period
     */
    END_OF_A_ONE_SIDE_ONLY_PERIOD('Z');

    private static final ActionAffectingState[] BY_WIRE = new ActionAffectingState[256];

    static {
        for (ActionAffectingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ActionAffectingState(char wire) {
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
    public static ActionAffectingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
