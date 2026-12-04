package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * Indicates the message trade type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfLastPrice {

    /**
     * First Traded Price
     */
    FIRST_TRADED_PRICE(4),

    /**
     * N Th Traded Price Resume After Unhalting Of The Instrument
     */
    N_TH_TRADED_PRICE_RESUME_AFTER_UNHALTING_OF_THE_INSTRUMENT(7);

    private static final TypeOfLastPrice[] VALUES = values();

    private final int wire;

    TypeOfLastPrice(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TypeOfLastPrice get(int wire) {
        for (TypeOfLastPrice value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
