package omi.flyweights.eurex.t7.eti.fbe.v10_0.enums;

/**
 * Defines the PartyDetailRoleQualifier values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyDetailRoleQualifier {

    /**
     * Trader
     */
    TRADER((short) 10),

    /**
     * Head Trader
     */
    HEAD_TRADER((short) 11),

    /**
     * Supervisor
     */
    SUPERVISOR((short) 12),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyDetailRoleQualifier[] BY_WIRE = new PartyDetailRoleQualifier[256];

    static {
        for (PartyDetailRoleQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyDetailRoleQualifier(short wire) {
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
    public static PartyDetailRoleQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
