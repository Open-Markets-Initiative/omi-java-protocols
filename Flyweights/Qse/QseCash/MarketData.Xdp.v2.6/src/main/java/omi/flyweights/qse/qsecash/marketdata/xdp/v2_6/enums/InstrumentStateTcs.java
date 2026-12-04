package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates if trade declaration/reporting is authorized in TCS
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentStateTcs {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Instrument Is Forbidden
     */
    INSTRUMENT_IS_FORBIDDEN('S'),

    /**
     * Instrument Is Authorized
     */
    INSTRUMENT_IS_AUTHORIZED('A');

    private static final InstrumentStateTcs[] BY_WIRE = new InstrumentStateTcs[256];

    static {
        for (InstrumentStateTcs value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentStateTcs(char wire) {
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
    public static InstrumentStateTcs get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
