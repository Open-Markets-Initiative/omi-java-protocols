package omi.flyweights.otcmarkets.linkats.multicast.link.v4_3.enums;

/**
 * The market tier assigned by OTC Markets Group.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tier {

    /**
     * No tier assigned
     */
    NO_TIER((short) 0),

    /**
     * OTCQX U.S. Premier
     */
    OTCQXUS_PREMIER((short) 1),

    /**
     * OTCQX U.S.
     */
    OTCQXUS((short) 2),

    /**
     * OTCQX International Premier
     */
    OTCQX_INTERNATIONAL_PREMIER((short) 5),

    /**
     * OTCQX International
     */
    OTCQX_INTERNATIONAL((short) 6),

    /**
     * OTCQB market
     */
    OTCQB((short) 10),

    /**
     * OTC Bulletin Board only
     */
    OTCBB_ONLY((short) 11),

    /**
     * Pink Current Information
     */
    PINK_CURRENT((short) 20),

    /**
     * Pink Limited Information
     */
    PINK_LIMITED((short) 21),

    /**
     * Pink No Information
     */
    PINK_NO_INFORMATION((short) 22),

    /**
     * Grey Market
     */
    GREY_MARKET((short) 30),

    /**
     * Expert Market
     */
    EXPERT_MARKET((short) 40),

    /**
     * OTC Bonds
     */
    OTC_BONDS((short) 50);

    private static final Tier[] BY_WIRE = new Tier[256];

    static {
        for (Tier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Tier(short wire) {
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
    public static Tier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
