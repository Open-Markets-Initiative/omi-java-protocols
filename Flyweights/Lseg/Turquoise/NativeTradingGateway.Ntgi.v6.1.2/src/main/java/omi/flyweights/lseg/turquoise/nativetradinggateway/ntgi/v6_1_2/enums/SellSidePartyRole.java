package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Role of the specified Firm.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SellSidePartyRole {

    /**
     * Executing Firm
     */
    EXECUTING_FIRM((short) 1),

    /**
     * Counterparty Firm
     */
    COUNTERPARTY_FIRM((short) 17);

    private static final SellSidePartyRole[] BY_WIRE = new SellSidePartyRole[256];

    static {
        for (SellSidePartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SellSidePartyRole(short wire) {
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
    public static SellSidePartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
