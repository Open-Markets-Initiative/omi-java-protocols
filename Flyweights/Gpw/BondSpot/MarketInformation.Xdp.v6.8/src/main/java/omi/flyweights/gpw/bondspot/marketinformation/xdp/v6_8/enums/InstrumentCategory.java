package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Indicates to which category, the security belongs
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentCategory {

    /**
     * Stock
     */
    STOCK('A'),

    /**
     * Warrant And Certificate
     */
    WARRANT_AND_CERTIFICATE('W'),

    /**
     * Tracker
     */
    TRACKER('T'),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Option
     */
    OPTION('X'),

    /**
     * Bond Quoted On Information Fixing
     */
    BOND_QUOTED_ON_INFORMATION_FIXING('Z'),

    /**
     * Treasury Bills And Bonds Not Quoted On Information Fixing
     */
    TREASURY_BILLS_AND_BONDS_NOT_QUOTED_ON_INFORMATION_FIXING('O');

    private static final InstrumentCategory[] BY_WIRE = new InstrumentCategory[256];

    static {
        for (InstrumentCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentCategory(char wire) {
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
    public static InstrumentCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
