package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Market (Segment MIC) where execution took place.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastMarket {

    /**
     * Trqx Turquoise Lit Order Book
     */
    TRQX_TURQUOISE_LIT_ORDER_BOOK((short) 1, "Trqx Turquoise Lit Order Book"),

    /**
     * Trqm Turquoise Dark Order Book
     */
    TRQM_TURQUOISE_DARK_ORDER_BOOK((short) 2, "Trqm Turquoise Dark Order Book"),

    /**
     * Trqa Turquoise Periodic Auctions Order Book
     */
    TRQA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK((short) 3, "Trqa Turquoise Periodic Auctions Order Book"),

    /**
     * Tqex Turquoise Lit Order Book Tghe
     */
    TQEX_TURQUOISE_LIT_ORDER_BOOK_TGHE((short) 5, "Tqex Turquoise Lit Order Book Tghe"),

    /**
     * Tqem Turquoise Dark Order Book Tghe
     */
    TQEM_TURQUOISE_DARK_ORDER_BOOK_TGHE((short) 6, "Tqem Turquoise Dark Order Book Tghe"),

    /**
     * Tqea Turquoise Periodic Auctions Order Book Tghe
     */
    TQEA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TGHE((short) 7, "Tqea Turquoise Periodic Auctions Order Book Tghe");

    private final short wire;

    private final String description;

    LastMarket(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<LastMarket> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(TRQX_TURQUOISE_LIT_ORDER_BOOK);
            case 2 -> Optional.of(TRQM_TURQUOISE_DARK_ORDER_BOOK);
            case 3 -> Optional.of(TRQA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK);
            case 5 -> Optional.of(TQEX_TURQUOISE_LIT_ORDER_BOOK_TGHE);
            case 6 -> Optional.of(TQEM_TURQUOISE_DARK_ORDER_BOOK_TGHE);
            case 7 -> Optional.of(TQEA_TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TGHE);
            default -> Optional.empty();
        };
    }
}
