package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the RequestingPartyIdEnteringFirm values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestingPartyIdEnteringFirm {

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

    private static final RequestingPartyIdEnteringFirm[] BY_WIRE = new RequestingPartyIdEnteringFirm[256];

    static {
        for (RequestingPartyIdEnteringFirm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestingPartyIdEnteringFirm(short wire) {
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
    public static RequestingPartyIdEnteringFirm get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
