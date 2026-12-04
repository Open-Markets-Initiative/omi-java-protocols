package omi.flyweights.siac.opra.output.obi.v6_3_hft.enums;

/**
 * ASCII character that identifies the Participant or Processor that initiated the message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantId {

    /**
     * NYSE American
     */
    AMEX('A'),

    /**
     * Boston Options Exchange
     */
    BOX('B'),

    /**
     * Cboe Options Exchange
     */
    CBOE('C'),

    /**
     * MIAX Emerald
     */
    EMERALD('D'),

    /**
     * Cboe EDGX Options Exchange
     */
    EDGX('E'),

    /**
     * MX2 Options
     */
    MX_2('G'),

    /**
     * Nasdaq GEMX
     */
    GEMX('H'),

    /**
     * Nasdaq ISE
     */
    ISE('I'),

    /**
     * Nasdaq MRX
     */
    MRX('J'),

    /**
     * Miami International Securities Exchange
     */
    MIAX('M'),

    /**
     * NYSE ARCA
     */
    NYSE('N'),

    /**
     * Options Price Reporting Authority
     */
    OPRA('O'),

    /**
     * MIAX PEARL
     */
    PEARL('P'),

    /**
     * NASDAQ Options Market
     */
    NASD('Q'),

    /**
     * MIAX Sapphire
     */
    SPHR('S'),

    /**
     * NASDAQ BX Options
     */
    BX('T'),

    /**
     * Members Options Exchange
     */
    MEMX('U'),

    /**
     * IEX Options LLC
     */
    IEX('V'),

    /**
     * Cboe C2 Options Exchange
     */
    C2('W'),

    /**
     * NASDAQ PHLX
     */
    PHLX('X'),

    /**
     * Cboe BZX Options Exchange
     */
    BATS('Z');

    private static final ParticipantId[] BY_WIRE = new ParticipantId[256];

    static {
        for (ParticipantId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ParticipantId(char wire) {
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
    public static ParticipantId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
