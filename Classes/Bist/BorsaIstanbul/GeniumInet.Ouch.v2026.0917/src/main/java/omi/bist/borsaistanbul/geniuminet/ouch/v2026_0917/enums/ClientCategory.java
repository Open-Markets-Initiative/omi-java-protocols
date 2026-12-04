package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Type of client. Not used by the derivatives market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientCategory {

    /**
     * Client
     */
    CLIENT((short) 1, "Client"),

    /**
     * House
     */
    HOUSE((short) 2, "House"),

    /**
     * Fund
     */
    FUND((short) 7, "Fund"),

    /**
     * Investment Trust
     */
    INVESTMENT_TRUST((short) 9, "Investment Trust"),

    /**
     * Primary Dealer Govt
     */
    PRIMARY_DEALER_GOVT((short) 10, "Primary Dealer Govt"),

    /**
     * Primary Dealer Corp
     */
    PRIMARY_DEALER_CORP((short) 11, "Primary Dealer Corp"),

    /**
     * Portfolio Mgmt Company
     */
    PORTFOLIO_MGMT_COMPANY((short) 12, "Portfolio Mgmt Company");

    private final short wire;

    private final String description;

    ClientCategory(short wire, String description) {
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
    public static Optional<ClientCategory> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CLIENT);
            case 2 -> Optional.of(HOUSE);
            case 7 -> Optional.of(FUND);
            case 9 -> Optional.of(INVESTMENT_TRUST);
            case 10 -> Optional.of(PRIMARY_DEALER_GOVT);
            case 11 -> Optional.of(PRIMARY_DEALER_CORP);
            case 12 -> Optional.of(PORTFOLIO_MGMT_COMPANY);
            default -> Optional.empty();
        };
    }
}
