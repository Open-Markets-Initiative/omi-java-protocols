package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * Identifies the type or role of the Party Id specified
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyRole {

    /**
     * ExecutingFirm
     */
    EXECUTING_FIRM((short) 1);

    private static final PartyRole[] BY_WIRE = new PartyRole[256];

    static {
        for (PartyRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyRole(short wire) {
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
    public static PartyRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
