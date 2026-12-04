package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * The field defines whether: -the NOP value being sent is a value calculated during the quotation based on the incoming TRANSACTION messages – and thus an estimated value -the NOP value being sent is the last on a given day -the value being sent is a verified value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenPositionIndicator {

    /**
     * Open Position During The Quotation Phase
     */
    OPEN_POSITION_DURING_THE_QUOTATION_PHASE('0'),

    /**
     * Open Position After The End Of The Trading Session
     */
    OPEN_POSITION_AFTER_THE_END_OF_THE_TRADING_SESSION('3'),

    /**
     * Open Position Before The Start Of The Trading Session Verified Data From The Previous Day
     */
    OPEN_POSITION_BEFORE_THE_START_OF_THE_TRADING_SESSION_VERIFIED_DATA_FROM_THE_PREVIOUS_DAY('5');

    private static final OpenPositionIndicator[] BY_WIRE = new OpenPositionIndicator[256];

    static {
        for (OpenPositionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenPositionIndicator(char wire) {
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
    public static OpenPositionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
