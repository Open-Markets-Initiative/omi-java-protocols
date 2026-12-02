package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the PartyIdEnteringFirm values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyIdEnteringFirm {

    /**
     * Participant
     */
    PARTICIPANT((short) 1),

    /**
     * Market Supervision
     */
    MARKET_SUPERVISION((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyIdEnteringFirm[] BY_WIRE = new PartyIdEnteringFirm[256];

    static {
        for (PartyIdEnteringFirm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyIdEnteringFirm(short wire) {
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
    public static PartyIdEnteringFirm get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
