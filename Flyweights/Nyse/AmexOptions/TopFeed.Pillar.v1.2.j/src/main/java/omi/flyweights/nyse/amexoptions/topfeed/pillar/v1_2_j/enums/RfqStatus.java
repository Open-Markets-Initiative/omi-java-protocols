package omi.flyweights.nyse.amexoptions.topfeed.pillar.v1_2_j.enums;

/**
 * This status field is used for CUBE/COA (Type = C).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RfqStatus {

    /**
     * Start Of Rfq Auction
     */
    START_OF_RFQ_AUCTION('O'),

    /**
     * End Of Rfq Auction
     */
    END_OF_RFQ_AUCTION('Q');

    private static final RfqStatus[] BY_WIRE = new RfqStatus[256];

    static {
        for (RfqStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RfqStatus(char wire) {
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
    public static RfqStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
