package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Identifies the type of contra party which the reported trade was executed against
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraPartyType {

    /**
     * Contra Party Is A Broker Dealer
     */
    CONTRA_PARTY_IS_A_BROKER_DEALER('D'),

    /**
     * Contra Party Is A Customer Non Finra Member
     */
    CONTRA_PARTY_IS_A_CUSTOMER_NON_FINRA_MEMBER('C'),

    /**
     * Contra Party Is A Non Member Affiliate
     */
    CONTRA_PARTY_IS_A_NON_MEMBER_AFFILIATE('A'),

    /**
     * Contra Party Is An Alternative Trading System Ats
     */
    CONTRA_PARTY_IS_AN_ALTERNATIVE_TRADING_SYSTEM_ATS('T');

    private static final ContraPartyType[] BY_WIRE = new ContraPartyType[256];

    static {
        for (ContraPartyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraPartyType(char wire) {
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
    public static ContraPartyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
