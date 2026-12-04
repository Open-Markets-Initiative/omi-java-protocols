package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PassiveOnlyOrder {

    /**
     * No Constraint
     */
    NO_CONSTRAINT((byte) 0, "No Constraint"),

    /**
     * Accept Order If Setting New Bbo Or Joining Existing Bbo
     */
    ACCEPT_ORDER_IF_SETTING_NEW_BBO_OR_JOINING_EXISTING_BBO((byte) 1, "Accept Order If Setting New Bbo Or Joining Existing Bbo"),

    /**
     * Accept Order If Joining Existing Bbo Or Within One Visible Price Point
     */
    ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_ONE_VISIBLE_PRICE_POINT((byte) 2, "Accept Order If Joining Existing Bbo Or Within One Visible Price Point"),

    /**
     * Accept Order If Joining Existing Bbo Or Within Two Visible Price Points
     */
    ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_TWO_VISIBLE_PRICE_POINTS((byte) 3, "Accept Order If Joining Existing Bbo Or Within Two Visible Price Points"),

    /**
     * Bi Opt Out Of Matching With Cbi
     */
    BI_OPT_OUT_OF_MATCHING_WITH_CBI((byte) 50, "Bi Opt Out Of Matching With Cbi"),

    /**
     * Accept Order Only If Passive Upon Order Entry
     */
    ACCEPT_ORDER_ONLY_IF_PASSIVE_UPON_ORDER_ENTRY((byte) 99, "Accept Order Only If Passive Upon Order Entry"),

    /**
     * Accept Order If Setting New Bbo
     */
    ACCEPT_ORDER_IF_SETTING_NEW_BBO((byte) 100, "Accept Order If Setting New Bbo");

    private final byte wire;

    private final String description;

    PassiveOnlyOrder(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<PassiveOnlyOrder> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_CONSTRAINT);
            case 1 -> Optional.of(ACCEPT_ORDER_IF_SETTING_NEW_BBO_OR_JOINING_EXISTING_BBO);
            case 2 -> Optional.of(ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_ONE_VISIBLE_PRICE_POINT);
            case 3 -> Optional.of(ACCEPT_ORDER_IF_JOINING_EXISTING_BBO_OR_WITHIN_TWO_VISIBLE_PRICE_POINTS);
            case 50 -> Optional.of(BI_OPT_OUT_OF_MATCHING_WITH_CBI);
            case 99 -> Optional.of(ACCEPT_ORDER_ONLY_IF_PASSIVE_UPON_ORDER_ENTRY);
            case 100 -> Optional.of(ACCEPT_ORDER_IF_SETTING_NEW_BBO);
            default -> Optional.empty();
        };
    }
}
