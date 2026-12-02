package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

/**
 * Defines the PartyIdSettlementLocation values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyIdSettlementLocation {

    /**
     * Clearstrem Banking Frankfurt
     */
    CLEARSTREM_BANKING_FRANKFURT((short) 1),

    /**
     * Clearstrem Banking Luxemburg
     */
    CLEARSTREM_BANKING_LUXEMBURG((short) 2),

    /**
     * CLS Group
     */
    CLS_GROUP((short) 3),

    /**
     * Euroclear
     */
    EUROCLEAR((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyIdSettlementLocation[] BY_WIRE = new PartyIdSettlementLocation[256];

    static {
        for (PartyIdSettlementLocation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyIdSettlementLocation(short wire) {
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
    public static PartyIdSettlementLocation get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
