package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgTypeExt {

    /**
     * Same Product As The Original Order Input
     */
    SAME_PRODUCT_AS_THE_ORIGINAL_ORDER_INPUT((short) 0, "Same Product As The Original Order Input"),

    /**
     * Single Leg Order With A Numeric Product Serial Number
     */
    SINGLE_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER((short) 1, "Single Leg Order With A Numeric Product Serial Number"),

    /**
     * Single Leg Order With A Textual Product Symbol
     */
    SINGLE_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL((short) 2, "Single Leg Order With A Textual Product Symbol"),

    /**
     * Multi Leg Order With A Numeric Product Serial Number
     */
    MULTI_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER((short) 3, "Multi Leg Order With A Numeric Product Serial Number"),

    /**
     * Multi Leg Order With A Textual Product Symbol
     */
    MULTI_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL((short) 4, "Multi Leg Order With A Textual Product Symbol"),

    /**
     * Unexpected Error Record
     */
    UNEXPECTED_ERROR_RECORD((short) 255, "Unexpected Error Record");

    private final short wire;

    private final String description;

    MsgTypeExt(short wire, String description) {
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
    public static Optional<MsgTypeExt> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SAME_PRODUCT_AS_THE_ORIGINAL_ORDER_INPUT);
            case 1 -> Optional.of(SINGLE_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER);
            case 2 -> Optional.of(SINGLE_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL);
            case 3 -> Optional.of(MULTI_LEG_ORDER_WITH_A_NUMERIC_PRODUCT_SERIAL_NUMBER);
            case 4 -> Optional.of(MULTI_LEG_ORDER_WITH_A_TEXTUAL_PRODUCT_SYMBOL);
            case 255 -> Optional.of(UNEXPECTED_ERROR_RECORD);
            default -> Optional.empty();
        };
    }
}
