package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexSettlementType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' '),

    /**
     * Instrument settles at the open
     */
    SETTLES_AT_THE_OPEN('O'),

    /**
     * Instrument settles at the close
     */
    SETTLES_AT_THE_CLOSE('C'),

    /**
     * Instrument settles at mid day
     */
    SETTLES_AT_MID_DAY('M');

    private static final IndexSettlementType[] BY_WIRE = new IndexSettlementType[256];

    static {
        for (IndexSettlementType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexSettlementType(char wire) {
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
    public static IndexSettlementType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
