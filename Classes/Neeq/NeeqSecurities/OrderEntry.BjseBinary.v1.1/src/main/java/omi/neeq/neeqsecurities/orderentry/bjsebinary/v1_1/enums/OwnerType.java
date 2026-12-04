package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Order owner type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OwnerType {

    /**
     * Individual Investor
     */
    INDIVIDUAL_INVESTOR(1, "Individual Investor"),

    /**
     * Exchange
     */
    EXCHANGE(101, "Exchange"),

    /**
     * Member
     */
    MEMBER(102, "Member"),

    /**
     * Institutional Investor
     */
    INSTITUTIONAL_INVESTOR(103, "Institutional Investor"),

    /**
     * Proprietary Trading
     */
    PROPRIETARY_TRADING(104, "Proprietary Trading"),

    /**
     * Liquidity Provider
     */
    LIQUIDITY_PROVIDER(105, "Liquidity Provider"),

    /**
     * Clearing Firm
     */
    CLEARING_FIRM(106, "Clearing Firm");

    private final int wire;

    private final String description;

    OwnerType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<OwnerType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(INDIVIDUAL_INVESTOR);
            case 101 -> Optional.of(EXCHANGE);
            case 102 -> Optional.of(MEMBER);
            case 103 -> Optional.of(INSTITUTIONAL_INVESTOR);
            case 104 -> Optional.of(PROPRIETARY_TRADING);
            case 105 -> Optional.of(LIQUIDITY_PROVIDER);
            case 106 -> Optional.of(CLEARING_FIRM);
            default -> Optional.empty();
        };
    }
}
