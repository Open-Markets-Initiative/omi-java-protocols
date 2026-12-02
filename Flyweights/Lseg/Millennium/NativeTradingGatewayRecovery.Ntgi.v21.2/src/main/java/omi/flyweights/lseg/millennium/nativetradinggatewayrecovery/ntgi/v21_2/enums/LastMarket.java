package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Market (Segment MIC) where execution took place.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastMarket {

    /**
     * Xlon On Exchange Lse Rm
     */
    XLON_ON_EXCHANGE_LSE_RM((short) 21),

    /**
     * Xlom On Exchange Non Aim Mtf
     */
    XLOM_ON_EXCHANGE_NON_AIM_MTF((short) 22),

    /**
     * Aimx On Exchange Aim Mtf
     */
    AIMX_ON_EXCHANGE_AIM_MTF((short) 23);

    private static final LastMarket[] BY_WIRE = new LastMarket[256];

    static {
        for (LastMarket value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LastMarket(short wire) {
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
    public static LastMarket get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
