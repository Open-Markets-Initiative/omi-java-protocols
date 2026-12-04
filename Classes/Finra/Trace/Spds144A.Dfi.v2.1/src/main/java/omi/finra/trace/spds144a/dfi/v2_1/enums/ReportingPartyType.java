package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Identifies the type of entity that reported the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReportingPartyType {

    /**
     * Reporting Party Is A Broker Dealer
     */
    REPORTING_PARTY_IS_A_BROKER_DEALER('D', "Reporting Party Is A Broker Dealer"),

    /**
     * Reporting Party Is An Alternative Trading System Ats
     */
    REPORTING_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS('T', "Reporting Party Is An Alternative Trading System Ats");

    private final char wire;

    private final String description;

    ReportingPartyType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ReportingPartyType> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(REPORTING_PARTY_IS_A_BROKER_DEALER);
            case 'T' -> Optional.of(REPORTING_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS);
            default -> Optional.empty();
        };
    }
}
