package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.types.Message;

/**
 * Represents the UnitClearMessage message from the MulticastMarketByPrice protocol.
 *
 * <p>
 * Instructs feed recipients to clear all orders for the Cboe Canada order book in the unit specified in the Sequenced Unit Header. Distributed in rare recovery events such as a data center fail-over.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnitClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Unit Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnitClearMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
