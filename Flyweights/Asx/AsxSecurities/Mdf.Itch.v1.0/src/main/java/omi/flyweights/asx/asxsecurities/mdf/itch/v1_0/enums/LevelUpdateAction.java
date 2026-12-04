package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Type of market update action.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LevelUpdateAction {

    /**
     * New price level added, or the number of price levels reduced with contents changed
     */
    NEW('N'),

    /**
     * Number of price levels remain the same but the contents of the price level changed
     */
    CHANGE('C'),

    /**
     * Price level removed compared to the last update
     */
    DELETE_FROM('D');

    private static final LevelUpdateAction[] BY_WIRE = new LevelUpdateAction[256];

    static {
        for (LevelUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LevelUpdateAction(char wire) {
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
    public static LevelUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
