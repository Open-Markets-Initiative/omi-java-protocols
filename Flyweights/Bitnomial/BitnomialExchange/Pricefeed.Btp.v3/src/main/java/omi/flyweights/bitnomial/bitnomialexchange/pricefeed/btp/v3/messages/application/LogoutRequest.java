package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Message;

/**
 * Represents the LogoutRequest message from the Pricefeed protocol.
 *
 * <p>
 * Logout request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #persistOrders()} starts, from the message's start.
     */
    public static final int PERSIST_ORDERS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Cancel-on-disconnect is default (unused, reserved)
     *
     * @return the character
     */
    public char persistOrders() {
        return (char) (buffer.getByte(offset + PERSIST_ORDERS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("persistOrders=").append(persistOrders());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
