package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PassiveOnlyOrder {

    /**
     * No Constraint
     */
    NO_CONSTRAINT((byte) 0),

    /**
     * Accept Order If Setting New Bbo Or Joining Existing Bbo
     */
    ACCEPT_ORDER_IF_SETTING_NEW_BBO_OR_JOINING_EXISTING_BBO((byte) 1),

    /**
     * Accept Order If Joining Existing Bbo Or Within One Visible Price Point
     */
    ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_ONE_VISIBLE_PRICE_POINT((byte) 2),

    /**
     * Accept Order If Joining Existing Bbo Or Within Two Visible Price Points
     */
    ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_TWO_VISIBLE_PRICE_POINTS((byte) 3),

    /**
     * Bi Opt Out Of Matching With Cbi
     */
    BI_OPT_OUT_OF_MATCHING_WITH_CBI((byte) 50),

    /**
     * Accept Order Only If Passive Upon Order Entry
     */
    ACCEPT_ORDER_ONLY_IF_PASSIVE_UPON_ORDER_ENTRY((byte) 99),

    /**
     * Accept Order If Setting New Bbo
     */
    ACCEPT_ORDER_IF_SETTING_NEW_BBO((byte) 100);

    private static final PassiveOnlyOrder[] BY_WIRE = new PassiveOnlyOrder[256];

    static {
        for (PassiveOnlyOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    PassiveOnlyOrder(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PassiveOnlyOrder get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
