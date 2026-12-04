package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * Market Identification Code (MIC) of the venue where the transaction was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VenueOfExecution {

    /**
     * Xlon On Exchange Lse Rm
     */
    XLON_ON_EXCHANGE_LSE_RM((short) 21),

    /**
     * Xlom On Exchange Non Aim Mft
     */
    XLOM_ON_EXCHANGE_NON_AIM_MFT((short) 22),

    /**
     * Aimx On Exchange Aim Mft
     */
    AIMX_ON_EXCHANGE_AIM_MFT((short) 23),

    /**
     * Xpvt On Exchange Private Security Market
     */
    XPVT_ON_EXCHANGE_PRIVATE_SECURITY_MARKET((short) 24),

    /**
     * Xlox On Exchange Mid Priced Executions
     */
    XLOX_ON_EXCHANGE_MID_PRICED_EXECUTIONS((short) 25),

    /**
     * Xloe London Stock Exchange 24
     */
    XLOE_LONDON_STOCK_EXCHANGE_24((short) 26);

    private static final VenueOfExecution[] BY_WIRE = new VenueOfExecution[256];

    static {
        for (VenueOfExecution value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    VenueOfExecution(short wire) {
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
    public static VenueOfExecution get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
