package omi._24x._24xequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * CustOrderCapacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CustOrderCapacityOptional {

    /**
     * MemberTradingOnTheirOwnAccount
     */
    MEMBER_TRADING_ON_THEIR_OWN_ACCOUNT((short) 1, "MemberTradingOnTheirOwnAccount"),

    /**
     * RetailCustomer
     */
    RETAIL_CUSTOMER((short) 5, "RetailCustomer"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * CustOrderCapacity
     */
    NO_VALUE((short) 255, "CustOrderCapacity");

    private final short wire;

    private final String description;

    CustOrderCapacityOptional(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<CustOrderCapacityOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MEMBER_TRADING_ON_THEIR_OWN_ACCOUNT);
            case 5 -> Optional.of(RETAIL_CUSTOMER);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
