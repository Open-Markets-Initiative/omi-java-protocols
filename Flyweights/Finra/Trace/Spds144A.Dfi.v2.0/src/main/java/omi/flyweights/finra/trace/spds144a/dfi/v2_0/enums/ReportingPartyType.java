package omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums;

/**
 * Identifies the type of entity that reported the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReportingPartyType {

    /**
     * Reporting Party Is A Broker Dealer
     */
    REPORTING_PARTY_IS_A_BROKER_DEALER('D'),

    /**
     * Reporting Party Is An Alternative Trading System Ats
     */
    REPORTING_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS('T');

    private static final ReportingPartyType[] BY_WIRE = new ReportingPartyType[256];

    static {
        for (ReportingPartyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReportingPartyType(char wire) {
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
    public static ReportingPartyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
