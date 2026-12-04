package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Instrument state: N = Normal. The instrument follows group state processing. F = Forbidden. Trading is forbidden for this instrument. Orders and quotes are rejected. R = Orders and quotes are processed in pre- opening if the group is in trading status.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentState {

    /**
     * Normal The Instrument Follows Group State Processing
     */
    NORMAL('N'),

    /**
     * Forbidden Trading Is Forbidden For This Instrument Orders And Quotes Are Rejected
     */
    FORBIDDEN('F'),

    /**
     * Orders And Quotes Are Processed In Pre Opening If The Group Is In Trading Status
     */
    ORDERS_AND_QUOTES_ARE_PROCESSED_IN_PRE_OPENING_IF_THE_GROUP_IS_IN_TRADING_STATUS('R');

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
