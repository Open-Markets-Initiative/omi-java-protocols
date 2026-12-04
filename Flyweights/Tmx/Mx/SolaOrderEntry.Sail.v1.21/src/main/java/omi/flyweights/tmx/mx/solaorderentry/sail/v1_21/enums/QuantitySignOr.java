package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantitySignOr {

    /**
     * Adds The Incoming Quantity To The Booked Quantity
     */
    ADDS_THE_INCOMING_QUANTITY_TO_THE_BOOKED_QUANTITY('+'),

    /**
     * Subtracts The Incoming Quantity From The Booked Quantity
     */
    SUBTRACTS_THE_INCOMING_QUANTITY_FROM_THE_BOOKED_QUANTITY('-'),

    /**
     * Replaces The Booked Quantity With The Incoming Quantity
     */
    REPLACES_THE_BOOKED_QUANTITY_WITH_THE_INCOMING_QUANTITY('=');

    private static final QuantitySignOr[] BY_WIRE = new QuantitySignOr[256];

    static {
        for (QuantitySignOr value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuantitySignOr(char wire) {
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
    public static QuantitySignOr get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
