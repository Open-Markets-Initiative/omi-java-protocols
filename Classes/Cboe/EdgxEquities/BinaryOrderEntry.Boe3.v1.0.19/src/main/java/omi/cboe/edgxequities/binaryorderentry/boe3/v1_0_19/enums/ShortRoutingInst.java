package omi.cboe.edgxequities.binaryorderentry.boe3.v1_0_19.enums;

import java.util.Optional;

/**
 * See RoutingInst, first character only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortRoutingInst {

    /**
     * Book Only (not routable, will remove from local book)
     */
    BOOK_ONLY('B', "Book Only (not routable, will remove from local book)"),

    /**
     * Post Only (not routable)
     */
    POST_ONLY('P', "Post Only (not routable)"),

    /**
     * Routable
     */
    ROUTABLE('R', "Routable"),

    /**
     * Super Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order). May remove liquidity after posting.
     */
    SUPER_AGGRESSIVE('S', "Super Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order). May remove liquidity after posting."),

    /**
     * Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order)
     */
    AGGRESSIVE('X', "Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order)"),

    /**
     * Super Aggressive When Odd Lot (routable order will be automatically assigned Super Aggressive status when it becomes an odd lot)
     */
    SUPER_AGGRESSIVE_WHEN_ODD_LOT('K', "Super Aggressive When Odd Lot (routable order will be automatically assigned Super Aggressive status when it becomes an odd lot)"),

    /**
     * Post to Away (a limit order that will post remainder to an away venue specified in ExDestination for applicable routing strategies)
     */
    POST_TO_AWAY('A', "Post to Away (a limit order that will post remainder to an away venue specified in ExDestination for applicable routing strategies)"),

    /**
     * Non-Displayed Swap - Book only, Hidden order that may remove liquidity after posting. Requires DisplayIndicator = I.
     */
    NON_DISPLAYED_SWAP('N', "Non-Displayed Swap - Book only, Hidden order that may remove liquidity after posting. Requires DisplayIndicator = I.");

    private final char wire;

    private final String description;

    ShortRoutingInst(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ShortRoutingInst> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BOOK_ONLY);
            case 'P' -> Optional.of(POST_ONLY);
            case 'R' -> Optional.of(ROUTABLE);
            case 'S' -> Optional.of(SUPER_AGGRESSIVE);
            case 'X' -> Optional.of(AGGRESSIVE);
            case 'K' -> Optional.of(SUPER_AGGRESSIVE_WHEN_ODD_LOT);
            case 'A' -> Optional.of(POST_TO_AWAY);
            case 'N' -> Optional.of(NON_DISPLAYED_SWAP);
            default -> Optional.empty();
        };
    }
}
