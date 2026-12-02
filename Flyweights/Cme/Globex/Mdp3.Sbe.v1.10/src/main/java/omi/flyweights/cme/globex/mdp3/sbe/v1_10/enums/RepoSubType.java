package omi.flyweights.cme.globex.mdp3.sbe.v1_10.enums;

/**
 * Repo Sub Security Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RepoSubType {

    /**
     * Repo on a single underlying instrument
     */
    SPECIAL((short) 0),

    /**
     * General Collateral Repo on a single or basket of eligible underlyings, allocation at BrokerTec
     */
    GC((short) 1),

    /**
     * General Collateral Repo on a single or basket of eligible underlyings, allocation outside of BrokerTec, such as at the clearer, tri-party agent, etc.
     */
    GC_FOR_DBV((short) 2);

    private static final RepoSubType[] BY_WIRE = new RepoSubType[256];

    static {
        for (RepoSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RepoSubType(short wire) {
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
    public static RepoSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
