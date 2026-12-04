package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * Mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Mode {

    /**
     * DontChangeOrderQty
     */
    DONT_CHANGE_ORDER_QTY((short) 0, "DontChangeOrderQty"),

    /**
     * ChangeOrderQty
     */
    CHANGE_ORDER_QTY((short) 1, "ChangeOrderQty"),

    /**
     * CheckOrderQtyAndCancelOrder
     */
    CHECK_ORDER_QTY_AND_CANCEL_ORDER((short) 2, "CheckOrderQtyAndCancelOrder"),

    /**
     * FixStyleReplace
     */
    FIX_STYLE_REPLACE((short) 3, "FixStyleReplace");

    private final short wire;

    private final String description;

    Mode(short wire, String description) {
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
    public static Optional<Mode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DONT_CHANGE_ORDER_QTY);
            case 1 -> Optional.of(CHANGE_ORDER_QTY);
            case 2 -> Optional.of(CHECK_ORDER_QTY_AND_CANCEL_ORDER);
            case 3 -> Optional.of(FIX_STYLE_REPLACE);
            default -> Optional.empty();
        };
    }
}
