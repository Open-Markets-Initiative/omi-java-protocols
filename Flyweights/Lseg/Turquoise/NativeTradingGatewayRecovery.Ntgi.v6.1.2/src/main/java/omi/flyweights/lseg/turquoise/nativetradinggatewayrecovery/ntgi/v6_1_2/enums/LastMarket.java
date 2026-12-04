package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Market (Segment MIC) where execution took place.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastMarket {

    /**
     * Trqx Turquoise Lit Order Book
     */
    TRQX_TURQUOISE_LIT_ORDER_BOOK((short) 1),

    /**
     * Trqm Turquoise Dark Order Book
     */
    TRQM_TURQUOISE_DARK_ORDER_BOOK((short) 2),

    /**
     * Trqa Turquoise Periodic Auctions Order Book
     */
    TRQA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK((short) 3),

    /**
     * Tqex Turquoise Lit Order Book Tghe
     */
    TQEX_TURQUOISE_LIT_ORDER_BOOK_TGHE((short) 5),

    /**
     * Tqem Turquoise Dark Order Book Tghe
     */
    TQEM_TURQUOISE_DARK_ORDER_BOOK_TGHE((short) 6),

    /**
     * Tqea Turquoise Periodic Auctions Order Book Tghe
     */
    TQEA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TGHE((short) 7);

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
