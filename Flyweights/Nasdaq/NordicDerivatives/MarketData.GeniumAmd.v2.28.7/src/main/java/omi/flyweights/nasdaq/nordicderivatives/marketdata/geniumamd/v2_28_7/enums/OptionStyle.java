package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

/**
 * Defines the style of option. 0 = Not applicable 1 = American 2 = European 3 = Asian
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum OptionStyle {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(0),

    /**
     * American
     */
    AMERICAN(1),

    /**
     * European
     */
    EUROPEAN(2),

    /**
     * Asian
     */
    ASIAN(3);

    private static final OptionStyle[] VALUES = values();

    private final int wire;

    OptionStyle(int wire) {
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
    public static OptionStyle get(int wire) {
        for (OptionStyle value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
