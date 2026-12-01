package omi.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

import java.util.Optional;

/**
 * Customer Order Handling Instruction:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerOrderHandlingInstruction {

    /**
     * Desk
     */
    DESK('W', "Desk"),

    /**
     * Electronic
     */
    ELECTRONIC('Y', "Electronic"),

    /**
     * Vendor Provided Platform Billed By Executing Broker
     */
    VENDOR_PROVIDED_PLATFORM_BILLED_BY_EXECUTING_BROKER('C', "Vendor Provided Platform Billed By Executing Broker"),

    /**
     * Sponsored Access Via Exchange Api Or Fix Provided By Executing Broker
     */
    SPONSORED_ACCESS_VIA_EXCHANGE_API_OR_FIX_PROVIDED_BY_EXECUTING_BROKER('G', "Sponsored Access Via Exchange Api Or Fix Provided By Executing Broker"),

    /**
     * Premium Algorithmic Trading Provider Billed By Executing Broker
     */
    PREMIUM_ALGORITHMIC_TRADING_PROVIDER_BILLED_BY_EXECUTING_BROKER('H', "Premium Algorithmic Trading Provider Billed By Executing Broker"),

    /**
     * Other
     */
    OTHER('D', "Other");

    private final char wire;

    private final String description;

    CustomerOrderHandlingInstruction(char wire, String description) {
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
    public static Optional<CustomerOrderHandlingInstruction> fromWire(char wire) {
        return switch (wire) {
            case 'W' -> Optional.of(DESK);
            case 'Y' -> Optional.of(ELECTRONIC);
            case 'C' -> Optional.of(VENDOR_PROVIDED_PLATFORM_BILLED_BY_EXECUTING_BROKER);
            case 'G' -> Optional.of(SPONSORED_ACCESS_VIA_EXCHANGE_API_OR_FIX_PROVIDED_BY_EXECUTING_BROKER);
            case 'H' -> Optional.of(PREMIUM_ALGORITHMIC_TRADING_PROVIDER_BILLED_BY_EXECUTING_BROKER);
            case 'D' -> Optional.of(OTHER);
            default -> Optional.empty();
        };
    }
}
