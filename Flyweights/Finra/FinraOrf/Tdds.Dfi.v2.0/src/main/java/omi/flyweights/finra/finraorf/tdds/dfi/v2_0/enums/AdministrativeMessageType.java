package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * Administrative message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdministrativeMessageType {

    /**
     * A variable length, free-form text message format will be used on an as-needed basis
     */
    GENERAL_ADMINISTRATIVE_MESSAGE('A'),

    /**
     * The closing trade summary will reflect the daily high, low, and closing prices as well as the total volume for the security
     */
    CLOSING_TRADE_SUMMARY_REPORT_MESSAGE('2'),

    /**
     * FINRA will disseminate this message to inform customers of trading actions, such as halts or trading resumptions which affect individual OTCBB or Other OTC securities
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * FINRA will disseminate this message to inform customers of an extraordinary market event trading action or a market wide circuit breaker event which will affect all security symbols for either OTCBB, Other OTC or both OTCBB and Other OTC market places
     */
    MARKET_WIDE_CIRCUIT_BREAKER_EVENT_MESSAGE('M');

    private static final AdministrativeMessageType[] BY_WIRE = new AdministrativeMessageType[256];

    static {
        for (AdministrativeMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AdministrativeMessageType(char wire) {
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
    public static AdministrativeMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
