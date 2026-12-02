package omi.flyweights.siac.opra.input.obi.v5_0_i.enums;

/**
 * Equity And Index Last Sale message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityAndIndexLastSaleMessageType {

    /**
     * Canc
     */
    CANC('A'),

    /**
     * Oseq
     */
    OSEQ('B'),

    /**
     * Cncl
     */
    CNCL('C'),

    /**
     * Late
     */
    LATE('D'),

    /**
     * Cnco
     */
    CNCO('E'),

    /**
     * Open
     */
    OPEN('F'),

    /**
     * Cnol
     */
    CNOL('G'),

    /**
     * Opnl
     */
    OPNL('H'),

    /**
     * Auto
     */
    AUTO('I'),

    /**
     * Reop
     */
    REOP('J'),

    /**
     * Isoi
     */
    ISOI('S'),

    /**
     * Slan
     */
    SLAN('a'),

    /**
     * Slai
     */
    SLAI('b'),

    /**
     * Slcn
     */
    SLCN('c'),

    /**
     * Scli
     */
    SCLI('d'),

    /**
     * Slft
     */
    SLFT('e'),

    /**
     * Mlet
     */
    MLET('f'),

    /**
     * Mlat
     */
    MLAT('g'),

    /**
     * Mlct
     */
    MLCT('h'),

    /**
     * Mlft
     */
    MLFT('i'),

    /**
     * Mesl
     */
    MESL('j'),

    /**
     * Tlat
     */
    TLAT('k'),

    /**
     * Masl
     */
    MASL('l'),

    /**
     * Mfsl
     */
    MFSL('m'),

    /**
     * Tlet
     */
    TLET('n'),

    /**
     * Tlct
     */
    TLCT('o'),

    /**
     * Tlft
     */
    TLFT('p'),

    /**
     * Tesl
     */
    TESL('q'),

    /**
     * Tasl
     */
    TASL('r'),

    /**
     * Tfsl
     */
    TFSL('s'),

    /**
     * Cbmo
     */
    CBMO('t'),

    /**
     * Mctp
     */
    MCTP('u'),

    /**
     * Exht
     */
    EXHT('v');

    private static final EquityAndIndexLastSaleMessageType[] BY_WIRE = new EquityAndIndexLastSaleMessageType[256];

    static {
        for (EquityAndIndexLastSaleMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityAndIndexLastSaleMessageType(char wire) {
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
    public static EquityAndIndexLastSaleMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
