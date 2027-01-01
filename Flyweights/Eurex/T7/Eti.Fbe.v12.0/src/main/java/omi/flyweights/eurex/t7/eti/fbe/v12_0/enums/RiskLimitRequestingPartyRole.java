package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

/**
 * Defines the RiskLimitRequestingPartyRole values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskLimitRequestingPartyRole {

    /**
     * requested by Clearing firm
     */
    CLEARING_FIRM((short) 4),

    /**
     * requested by Exchange
     */
    EXCHANGE((short) 22),

    /**
     * requested by Executing firm
     */
    EXECUTING_UNIT((short) 59),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RiskLimitRequestingPartyRole[] BY_WIRE = new RiskLimitRequestingPartyRole[256];

    static {
        for (RiskLimitRequestingPartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskLimitRequestingPartyRole(short wire) {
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
    public static RiskLimitRequestingPartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
