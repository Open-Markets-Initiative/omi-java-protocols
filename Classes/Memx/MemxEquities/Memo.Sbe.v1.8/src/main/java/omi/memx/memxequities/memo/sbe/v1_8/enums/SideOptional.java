package omi.memx.memxequities.memo.sbe.v1_8.enums;

import java.util.Optional;

/**
 * Side of order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SideOptional {

    /**
     * Buy
     */
    BUY((short) 1, "Buy"),

    /**
     * Sell
     */
    SELL((short) 2, "Sell"),

    /**
     * SellShort
     */
    SELL_SHORT((short) 3, "SellShort"),

    /**
     * SellShortExempt
     */
    SELL_SHORT_EXEMPT((short) 4, "SellShortExempt"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * Side
     */
    NO_VALUE((short) 255, "Side");

    private final short wire;

    private final String description;

    SideOptional(short wire, String description) {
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
    public static Optional<SideOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(BUY);
            case 2 -> Optional.of(SELL);
            case 3 -> Optional.of(SELL_SHORT);
            case 4 -> Optional.of(SELL_SHORT_EXEMPT);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
