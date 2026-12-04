package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

/**
 * Auction (DNF) - Only non-customer orders can opt out of Flash Auction This instruction is ignored for complex orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FlashInst {

    /**
     * DefaultD=Do not start Flash
     */
    DEFAULT_D_DO_NOT_START_FLASH(' '),

    /**
     * Do not start Flash Auction (DNF)
     */
    DO_NOT_START_FLASH_AUCTION_DNF('D');

    private static final FlashInst[] BY_WIRE = new FlashInst[256];

    static {
        for (FlashInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FlashInst(char wire) {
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
    public static FlashInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
