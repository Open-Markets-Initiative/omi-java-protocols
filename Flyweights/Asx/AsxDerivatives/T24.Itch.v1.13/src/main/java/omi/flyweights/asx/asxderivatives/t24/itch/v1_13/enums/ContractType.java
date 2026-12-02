package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums;

/**
 * Indicates the type of contract.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContractType {

    /**
     * Future or Forward contract (CFUT)
     */
    CFUT('F'),

    /**
     * Regular Option contract (COPTA)
     */
    COPTA('O'),

    /**
     * Equity Option contract (EOPTA)
     */
    EOPTA('E'),

    /**
     * Single Session Option (OOPT)
     */
    OOPT('N'),

    /**
     * Calendar or Intra-Spread contract (CSPRD)
     */
    CSPRD('S'),

    /**
     * Arbitrage or Inter-Spread contract (SPRD)
     */
    SPRD('A'),

    /**
     * Equity CFD or Share Future (SFUT)
     */
    SFUT('D');

    private static final ContractType[] BY_WIRE = new ContractType[256];

    static {
        for (ContractType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContractType(char wire) {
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
    public static ContractType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
