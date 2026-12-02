package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_49.enums;

/**
 * Corresponds to PartyRole (452) in Cboe FIX. Contains the PartyRole specified on this leg on the trade capture, if any. Reflected back on trade capture report confirmations. 1 = ExecutingFirm (default) (if used, must be set on both sides. Is not permitted for bilateral trades) 2 = EnteringFirm (the party reporting the trade. Should not be used for the second leg) 3 = ContraFirm (the party the trade is alleged against)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PartyRole {

    /**
     * ExecutingFirm (default) (if used, must be set on both sides. Is not permitted for bilateral trades)
     */
    EXECUTING_FIRM('1'),

    /**
     * EnteringFirm (the party reporting the trade. Should not be used for the second leg)
     */
    ENTERING_FIRM('2'),

    /**
     * ContraFirm (the party the trade is alleged against)
     */
    CONTRA_FIRM('3');

    private static final PartyRole[] BY_WIRE = new PartyRole[256];

    static {
        for (PartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PartyRole(char wire) {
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
    public static PartyRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
