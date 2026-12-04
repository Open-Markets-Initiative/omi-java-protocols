package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the state of the instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentState {

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Auction
     */
    AUCTION('A'),

    /**
     * Inherited Following The State Of The Class The Instrument Belongs To
     */
    INHERITED_FOLLOWING_THE_STATE_OF_THE_CLASS_THE_INSTRUMENT_BELONGS_TO(' ');

    private static final InstrumentState[] BY_WIRE = new InstrumentState[256];

    static {
        for (InstrumentState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentState(char wire) {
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
    public static InstrumentState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
