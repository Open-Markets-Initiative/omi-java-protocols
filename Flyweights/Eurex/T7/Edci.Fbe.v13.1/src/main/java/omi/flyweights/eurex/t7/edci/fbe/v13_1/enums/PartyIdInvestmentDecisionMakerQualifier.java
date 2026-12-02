package omi.flyweights.eurex.t7.edci.fbe.v13_1.enums;

/**
 * Defines the PartyIdInvestmentDecisionMakerQualifier values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PartyIdInvestmentDecisionMakerQualifier {

    /**
     * Algo
     */
    ALGO((short) 22),

    /**
     * Human/Natural person
     */
    HUMAN((short) 24),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PartyIdInvestmentDecisionMakerQualifier[] BY_WIRE = new PartyIdInvestmentDecisionMakerQualifier[256];

    static {
        for (PartyIdInvestmentDecisionMakerQualifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PartyIdInvestmentDecisionMakerQualifier(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PartyIdInvestmentDecisionMakerQualifier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
