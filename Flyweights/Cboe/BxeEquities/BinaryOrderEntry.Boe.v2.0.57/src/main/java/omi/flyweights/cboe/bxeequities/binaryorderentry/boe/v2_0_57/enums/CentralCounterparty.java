package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_57.enums;

/**
 * Defines the CentralCounterparty values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CentralCounterparty {

    /**
     * EuroCCP NV.
     */
    EURO_CCP_NV('E'),

    /**
     * LCH Ltd (London)
     */
    LCH_LTD('L'),

    /**
     * LCH SA (Paris)
     */
    LCH_SA('S'),

    /**
     * SIX x-clear
     */
    SIX_X_CLEAR('X'),

    /**
     * None - Clearing Suppressed for self match.
     */
    NONE_CLEARING_SUPPRESSED_FOR_SELF_MATCH('N');

    private static final CentralCounterparty[] BY_WIRE = new CentralCounterparty[256];

    static {
        for (CentralCounterparty value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CentralCounterparty(char wire) {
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
    public static CentralCounterparty get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
