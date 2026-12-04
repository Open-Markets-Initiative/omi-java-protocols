package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Indicates the order book that generated the execution report.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetBook {

    /**
     * Turquoise Dark Order Book Trqm Or Tqem
     */
    TURQUOISE_DARK_ORDER_BOOK_TRQM_OR_TQEM((short) 0, "Turquoise Dark Order Book Trqm Or Tqem"),

    /**
     * Turquoise Lit Order Book Trqx Or Tqex
     */
    TURQUOISE_LIT_ORDER_BOOK_TRQX_OR_TQEX((short) 1, "Turquoise Lit Order Book Trqx Or Tqex"),

    /**
     * Turquoise Dark Lit Sweep Trqm And Trqx Or Tqem And Tqex
     */
    TURQUOISE_DARK_LIT_SWEEP_TRQM_AND_TRQX_OR_TQEM_AND_TQEX((short) 3, "Turquoise Dark Lit Sweep Trqm And Trqx Or Tqem And Tqex"),

    /**
     * Turquoise Periodic Auctions Order Book Trqa Or Tqea
     */
    TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TRQA_OR_TQEA((short) 4, "Turquoise Periodic Auctions Order Book Trqa Or Tqea");

    private final short wire;

    private final String description;

    TargetBook(short wire, String description) {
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
    public static Optional<TargetBook> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(TURQUOISE_DARK_ORDER_BOOK_TRQM_OR_TQEM);
            case 1 -> Optional.of(TURQUOISE_LIT_ORDER_BOOK_TRQX_OR_TQEX);
            case 3 -> Optional.of(TURQUOISE_DARK_LIT_SWEEP_TRQM_AND_TRQX_OR_TQEM_AND_TQEX);
            case 4 -> Optional.of(TURQUOISE_PERIODIC_AUCTIONS_ORDER_BOOK_TRQA_OR_TQEA);
            default -> Optional.empty();
        };
    }
}
