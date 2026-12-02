package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Type of instrument update action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentUpdateAction {

    /**
     * Instrument is added
     */
    ADD('A'),

    /**
     * Instrument is deleted
     */
    DELETE('D'),

    /**
     * Instrument is modified
     */
    MODIFY('M');

    private static final InstrumentUpdateAction[] BY_WIRE = new InstrumentUpdateAction[256];

    static {
        for (InstrumentUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentUpdateAction(char wire) {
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
    public static InstrumentUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
