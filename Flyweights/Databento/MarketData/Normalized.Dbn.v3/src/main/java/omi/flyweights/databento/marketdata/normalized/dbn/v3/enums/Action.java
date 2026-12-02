package omi.flyweights.databento.marketdata.normalized.dbn.v3.enums;

/**
 * The event action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * A new order was added to the book
     */
    ADD('A'),

    /**
     * An order was fully or partially cancelled
     */
    CANCEL('C'),

    /**
     * An existing order was filled; does not affect the book
     */
    FILL('F'),

    /**
     * An existing order was modified: price and/or size
     */
    MODIFY('M'),

    /**
     * Has no effect on the book, but may carry flags or other information
     */
    NONE('N'),

    /**
     * Reset the book; clear all orders for an instrument
     */
    CLEAR('R'),

    /**
     * An aggressing order traded; does not affect the book
     */
    TRADE('T');

    private static final Action[] BY_WIRE = new Action[256];

    static {
        for (Action value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Action(char wire) {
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
    public static Action get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
