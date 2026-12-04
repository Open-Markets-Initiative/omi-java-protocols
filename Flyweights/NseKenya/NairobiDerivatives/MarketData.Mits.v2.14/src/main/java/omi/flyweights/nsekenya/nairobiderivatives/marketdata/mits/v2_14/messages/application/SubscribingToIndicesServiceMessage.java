package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Represents the SubscribingToIndicesServiceMessage message from the MarketData protocol.
 *
 * <p>
 * Subscribe or unsubscribe from the indices service.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubscribingToIndicesServiceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subscribing To Indices Service Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #subscribe()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubscribingToIndicesServiceMessage() {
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
     * Indicates if the user would like to subscribe or unsubscribe from the service.
     *
     * @return the value
     */
    public short subscribe() {
        return (short) (buffer.getByte(offset + SUBSCRIBE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("subscribe=").append(subscribe());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
