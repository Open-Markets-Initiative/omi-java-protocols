package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * Order level parameter to allow clients to specify that they would like their order to rest prior to execution, with flexibility for visible orders to rest at a specified price level on the book.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PassiveOnlyOrder {

    /**
     * No Constraint
     */
    NO_CONSTRAINT((short) 0),

    /**
     * Only Accept Order If It Will Not Match With Visible Contra Order Otherwise Expire Order
     */
    ONLY_ACCEPT_ORDER_IF_IT_WILL_NOT_MATCH_WITH_VISIBLE_CONTRA_ORDER_OTHERWISE_EXPIRE_ORDER((short) 99),

    /**
     * Only Accept Order If Setting New Visible Bbo Otherwise Expire Order
     */
    ONLY_ACCEPT_ORDER_IF_SETTING_NEW_VISIBLE_BBO_OTHERWISE_EXPIRE_ORDER((short) 100),

    /**
     * Only Accept Order If Setting New Bbo Or Joining Existing Bbo Otherwise Expire Order
     */
    ONLY_ACCEPT_ORDER_IF_SETTING_NEW_BBO_OR_JOINING_EXISTING_BBO_OTHERWISE_EXPIRE_ORDER((short) 1),

    /**
     * Only Accept Order If Will Be At Bbo Or Within One Visible Price Point Otherwise Expire Order
     */
    ONLY_ACCEPT_ORDER_IF_WILL_BE_AT_BBO_OR_WITHIN_ONE_VISIBLE_PRICE_POINT_OTHERWISE_EXPIRE_ORDER((short) 2),

    /**
     * Only Accept Order If Will Be At Bbo Or Within Two Visible Price Points Otherwise Expire Order
     */
    ONLY_ACCEPT_ORDER_IF_WILL_BE_AT_BBO_OR_WITHIN_TWO_VISIBLE_PRICE_POINTS_OTHERWISE_EXPIRE_ORDER((short) 3);

    private static final PassiveOnlyOrder[] BY_WIRE = new PassiveOnlyOrder[256];

    static {
        for (PassiveOnlyOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PassiveOnlyOrder(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PassiveOnlyOrder get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
