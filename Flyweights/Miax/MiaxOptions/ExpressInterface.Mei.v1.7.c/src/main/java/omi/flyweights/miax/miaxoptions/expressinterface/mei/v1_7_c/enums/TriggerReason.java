package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

/**
 * Trigger Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerReason {

    /**
     * Exchange Initiated Mass Quote Cancel
     */
    EXCHANGE_INITIATED_MASS_QUOTE_CANCEL('E'),

    /**
     * Firm Initiated Mass Quote Cancel
     */
    FIRM_INITIATED_MASS_QUOTE_CANCEL('U'),

    /**
     * Arm Triggered Protection
     */
    ARM_TRIGGERED_PROTECTION('R'),

    /**
     * Trading halt.
     */
    TRADING_HALT('T');

    private static final TriggerReason[] BY_WIRE = new TriggerReason[256];

    static {
        for (TriggerReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerReason(char wire) {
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
    public static TriggerReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
