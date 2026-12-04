package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Indicates the order book that generated the execution report.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetBook {

    /**
     * Turquoise Dark Order Book Trqm Or Tqem
     */
    TURQUOISE_DARK_ORDER_BOOK_TRQM_OR_TQEM((short) 0),

    /**
     * Turquoise Lit Order Book Trqx Or Tqex
     */
    TURQUOISE_LIT_ORDER_BOOK_TRQX_OR_TQEX((short) 1),

    /**
     * Turquoise Dark Lit Sweep Trqm And Trqx Or Tqem And Tqex
     */
    TURQUOISE_DARK_LIT_SWEEP_TRQM_AND_TRQX_OR_TQEM_AND_TQEX((short) 3),

    /**
     * Turquoise Periodic Auctions Order Book Trqa Or Tqea
     */
    TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TRQA_OR_TQEA((short) 4);

    private static final TargetBook[] BY_WIRE = new TargetBook[256];

    static {
        for (TargetBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TargetBook(short wire) {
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
    public static TargetBook get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
