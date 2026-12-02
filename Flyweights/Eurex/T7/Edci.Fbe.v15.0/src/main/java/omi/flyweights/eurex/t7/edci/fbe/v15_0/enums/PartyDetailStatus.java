package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the PartyDetailStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyDetailStatus {

    /**
     * Active
     */
    ACTIVE((short) 0),

    /**
     * Suspend
     */
    SUSPEND((short) 1),

    /**
     * Rejected
     */
    REJECTED((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyDetailStatus[] BY_WIRE = new PartyDetailStatus[256];

    static {
        for (PartyDetailStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyDetailStatus(short wire) {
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
    public static PartyDetailStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
