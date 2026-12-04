package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Identifies the type of contra party which the reported trade was executed against
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraPartyType {

    /**
     * Contra Party Is A Broker Dealer
     */
    CONTRA_PARTY_IS_A_BROKER_DEALER('D', "Contra Party Is A Broker Dealer"),

    /**
     * Contra Party Is A Customer Non Finra Member
     */
    CONTRA_PARTY_IS_A_CUSTOMER_NON_FINRA_MEMBER('C', "Contra Party Is A Customer Non Finra Member"),

    /**
     * Contra Party Is A Non Member Affiliate
     */
    CONTRA_PARTY_IS_A_NON_MEMBER_AFFILIATE('A', "Contra Party Is A Non Member Affiliate"),

    /**
     * Contra Party Is An Alternative Trading System Ats
     */
    CONTRA_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS('T', "Contra Party Is An Alternative Trading System Ats");

    private final char wire;

    private final String description;

    ContraPartyType(char wire, String description) {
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
    public static Optional<ContraPartyType> fromWire(char wire) {
        return switch (wire) {
            case 'D' -> Optional.of(CONTRA_PARTY_IS_A_BROKER_DEALER);
            case 'C' -> Optional.of(CONTRA_PARTY_IS_A_CUSTOMER_NON_FINRA_MEMBER);
            case 'A' -> Optional.of(CONTRA_PARTY_IS_A_NON_MEMBER_AFFILIATE);
            case 'T' -> Optional.of(CONTRA_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS);
            default -> Optional.empty();
        };
    }
}
