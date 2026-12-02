package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

/**
 * Customer Order Handling Instruction:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerOrderHandlingInstruction {

    /**
     * Desk
     */
    DESK('W'),

    /**
     * Electronic
     */
    ELECTRONIC('Y'),

    /**
     * Vendor Provided Platform Billed By Executing Broker
     */
    VENDOR_PROVIDED_PLATFORM_BILLED_BY_EXECUTING_BROKER('C'),

    /**
     * Sponsored Access Via Exchange Api Or Fix Provided By Executing Broker
     */
    SPONSORED_ACCESS_VIA_EXCHANGE_API_OR_FIX_PROVIDED_BY_EXECUTING_BROKER('G'),

    /**
     * Premium Algorithmic Trading Provider Billed By Executing Broker
     */
    PREMIUM_ALGORITHMIC_TRADING_PROVIDER_BILLED_BY_EXECUTING_BROKER('H'),

    /**
     * Other
     */
    OTHER('D');

    private static final CustomerOrderHandlingInstruction[] BY_WIRE = new CustomerOrderHandlingInstruction[256];

    static {
        for (CustomerOrderHandlingInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerOrderHandlingInstruction(char wire) {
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
    public static CustomerOrderHandlingInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
