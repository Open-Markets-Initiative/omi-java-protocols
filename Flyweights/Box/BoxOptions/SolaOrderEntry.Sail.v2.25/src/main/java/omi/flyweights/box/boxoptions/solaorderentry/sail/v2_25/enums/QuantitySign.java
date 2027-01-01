package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * For a quote or an order update, it identifies how to handle the quantity: "+": Add the incoming quantity to the booked quantity "-": Subtract the incoming quantity from the booked quantity "=": Replace the booked quantity with the incoming quantity Participants are able to modify the quantity of an order by specifying the quantity variation from the original value (+, - signs) instead of being limited to specifying only the remaining quantity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantitySign {

    /**
     * Add The Incoming Quantity To The Booked Quantity
     */
    ADD_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY('+'),

    /**
     * Subtract The Incoming Quantity From The Booked Quantity
     */
    SUBTRACT_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY('-'),

    /**
     * Replace The Booked Quantity With The Incoming Quantity
     */
    REPLACE_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY('=');

    private static final QuantitySign[] BY_WIRE = new QuantitySign[256];

    static {
        for (QuantitySign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuantitySign(char wire) {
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
    public static QuantitySign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
