package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Amortization Type Code 1: Level Payment of Principal 2: Level Payment of Principal and Interest 3: Un-level Payment.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmortizationTypeCode {

    /**
     * Level Payment Of Principal
     */
    LEVEL_PAYMENT_OF_PRINCIPAL('1'),

    /**
     * Level Payment Of Principal And Interest
     */
    LEVEL_PAYMENT_OF_PRINCIPAL_AND_INTEREST('2'),

    /**
     * Un Level Payment
     */
    UN_LEVEL_PAYMENT('3');

    private static final AmortizationTypeCode[] BY_WIRE = new AmortizationTypeCode[256];

    static {
        for (AmortizationTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AmortizationTypeCode(char wire) {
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
    public static AmortizationTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
