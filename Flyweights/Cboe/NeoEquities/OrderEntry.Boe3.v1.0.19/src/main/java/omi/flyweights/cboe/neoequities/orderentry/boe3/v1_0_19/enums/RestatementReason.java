package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Reason for the restatement
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Reload Iceberg Display Size Refreshed
     */
    RELOAD_ICEBERG_DISPLAY_SIZE_REFRESHED('L'),

    /**
     * Reprice Ex Opr Mtl
     */
    REPRICE_EX_OPR_MTL('P'),

    /**
     * Partial Reduce Due Self Trade Prevention Result Based On No Trade Feat
     */
    PARTIAL_REDUCE_DUE_SELF_TRADE_PREVENTION_RESULT_BASED_ON_NO_TRADE_FEAT('W'),

    /**
     * Triggered Stop Order
     */
    TRIGGERED_STOP_ORDER('T');

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestatementReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
