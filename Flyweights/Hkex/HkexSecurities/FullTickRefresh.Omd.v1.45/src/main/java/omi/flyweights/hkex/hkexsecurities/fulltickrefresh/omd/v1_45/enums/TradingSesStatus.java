package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_45.enums;

/**
 * Status of the current trading session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSesStatus {

    /**
     * Unknown For No
     */
    UNKNOWN_FOR_NO((short) 0),

    /**
     * Halted For Ei
     */
    HALTED_FOR_EI((short) 10),

    /**
     * Pre Open For Pos Oi Nw Rm Ma Bl
     */
    PRE_OPEN_FOR_POS_OI_NW_RM_MA_BL((short) 20),

    /**
     * Open For Ct And Oc
     */
    OPEN_FOR_CT_AND_OC((short) 30),

    /**
     * Pre Close For Cas Rp Oi Nw Rc Ma
     */
    PRE_CLOSE_FOR_CAS_RP_OI_NW_RC_MA((short) 40),

    /**
     * Closed For Cl
     */
    CLOSED_FOR_CL((short) 50),

    /**
     * Day Closed For Dc
     */
    DAY_CLOSED_FOR_DC((short) 100);

    private static final TradingSesStatus[] BY_WIRE = new TradingSesStatus[256];

    static {
        for (TradingSesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSesStatus(short wire) {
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
    public static TradingSesStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
