package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.SubscribeToTicker;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.SubscriptionType;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;

/**
 * Represents the SubscriptionRequest message from the Esp protocol.
 *
 * <p>
 * Currenex will stream ESP messages to a MP once it receives a SubscriptionRequest message for the pair
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubscriptionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subscription Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #subscriptionType()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_TYPE_OFFSET = 4;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 5;

    /**
     * Where {@link #subscribeToTicker()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_TO_TICKER_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubscriptionRequest() {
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
     * Unique session id provided by Currenex
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Subscription Type
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionTypeRaw()}
     */
    public SubscriptionType subscriptionType() {
        return SubscriptionType.get(subscriptionTypeRaw());
    }

    /**
     * Subscription Type
     *
     * @return the value as it was sent
     */
    public char subscriptionTypeRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Numeric identifier for currency pair identified by the instrument id
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Subscribe to Trade Ticker message
     *
     * @return the value, or null when the protocol declares none for {@link #subscribeToTickerRaw()}
     */
    public SubscribeToTicker subscribeToTicker() {
        return SubscribeToTicker.get(subscribeToTickerRaw());
    }

    /**
     * Subscribe to Trade Ticker message
     *
     * @return the value as it was sent
     */
    public char subscribeToTickerRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIBE_TO_TICKER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        SubscriptionType subscriptionType = subscriptionType();
        if (subscriptionType == null) {
            builder.append(", subscriptionType=").append(subscriptionTypeRaw());
        }
        else {
            builder.append(", subscriptionType=").append(subscriptionType.name());
        }
        builder.append(", instrumentIndex=").append(instrumentIndex());
        SubscribeToTicker subscribeToTicker = subscribeToTicker();
        if (subscribeToTicker == null) {
            builder.append(", subscribeToTicker=").append(subscribeToTickerRaw());
        }
        else {
            builder.append(", subscribeToTicker=").append(subscribeToTicker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
