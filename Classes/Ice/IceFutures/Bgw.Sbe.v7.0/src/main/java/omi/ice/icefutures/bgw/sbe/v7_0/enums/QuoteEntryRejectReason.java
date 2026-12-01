package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * quoteEntryRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEntryRejectReason {

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * RiskProtectionActive
     */
    RISK_PROTECTION_ACTIVE((short) 102, "RiskProtectionActive"),

    /**
     * RiskProtectionActiveForSellSide
     */
    RISK_PROTECTION_ACTIVE_FOR_SELL_SIDE((short) 113, "RiskProtectionActiveForSellSide"),

    /**
     * quoteEntryRejectReason
     */
    NO_VALUE((short) 255, "quoteEntryRejectReason");

    private final short wire;

    private final String description;

    QuoteEntryRejectReason(short wire, String description) {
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
    public static Optional<QuoteEntryRejectReason> fromWire(short wire) {
        return switch (wire) {
            case 99 -> Optional.of(OTHER);
            case 102 -> Optional.of(RISK_PROTECTION_ACTIVE);
            case 113 -> Optional.of(RISK_PROTECTION_ACTIVE_FOR_SELL_SIDE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
