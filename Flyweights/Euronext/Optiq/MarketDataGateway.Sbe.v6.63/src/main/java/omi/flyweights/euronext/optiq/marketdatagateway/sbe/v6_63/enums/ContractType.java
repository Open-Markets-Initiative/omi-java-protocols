package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums;

/**
 * contractType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContractType {

    /**
     * Future
     */
    FUTURE('F'),

    /**
     * Option
     */
    OPTION('O'),

    /**
     * Underlying
     */
    UNDERLYING('U'),

    /**
     * contractType
     */
    NO_VALUE('0');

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
