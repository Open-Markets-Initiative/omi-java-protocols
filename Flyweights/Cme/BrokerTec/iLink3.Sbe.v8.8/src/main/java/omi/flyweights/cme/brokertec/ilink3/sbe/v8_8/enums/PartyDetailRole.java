package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Identifies the type of PartyDetailID. Required when NoPartyDetails(1671) &gt; 0
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum PartyDetailRole {

    /**
     * Executing Firm
     */
    EXECUTING_FIRM(1),

    /**
     * Customer Account
     */
    CUSTOMER_ACCOUNT(24),

    /**
     * Take Up Firm
     */
    TAKE_UP_FIRM(96),

    /**
     * Operator
     */
    OPERATOR(118),

    /**
     * Take Up Account
     */
    TAKE_UP_ACCOUNT(1000);

    private static final PartyDetailRole[] VALUES = values();

    private final int wire;

    PartyDetailRole(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PartyDetailRole get(int wire) {
        for (PartyDetailRole value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
