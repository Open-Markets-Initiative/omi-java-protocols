package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.enums.SubscribeToNowDepthOfBook;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.enums.SubscriptionType;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;

/**
 * Represents the SubscriptionRequestMessage message from the Now protocol.
 *
 * <p>
 * Request market data for a specific instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubscriptionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subscription Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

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
     * Where {@link #subscribeToNowDepthOfBook()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_TO_NOW_DEPTH_OF_BOOK_OFFSET = 7;

    /**
     * Where {@link #subscribeToNowPaidGivenWithBucketedSize()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_TO_NOW_PAID_GIVEN_WITH_BUCKETED_SIZE_OFFSET = 8;

    /**
     * Where {@link #subscribeToNowWamrWithConfidenceFactor()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_TO_NOW_WAMR_WITH_CONFIDENCE_FACTOR_OFFSET = 9;

    /**
     * Where {@link #subscribeToNowMidActivityIndicator()} starts, from the message's start.
     */
    public static final int SUBSCRIBE_TO_NOW_MID_ACTIVITY_INDICATOR_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubscriptionRequestMessage() {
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
     * Unique session ID
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * SubscriptionType
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionTypeRaw()}
     */
    public SubscriptionType subscriptionType() {
        return SubscriptionType.get(subscriptionTypeRaw());
    }

    /**
     * SubscriptionType
     *
     * @return the value as it was sent
     */
    public char subscriptionTypeRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument numeric index
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Subscribe to price updates with full depth of the book
     *
     * @return the value, or null when the protocol declares none for {@link #subscribeToNowDepthOfBookRaw()}
     */
    public SubscribeToNowDepthOfBook subscribeToNowDepthOfBook() {
        return SubscribeToNowDepthOfBook.get(subscribeToNowDepthOfBookRaw());
    }

    /**
     * Subscribe to price updates with full depth of the book
     *
     * @return the value as it was sent
     */
    public char subscribeToNowDepthOfBookRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIBE_TO_NOW_DEPTH_OF_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Subscribe to now paid/given with bucketed size
     *
     * @return the character
     */
    public char subscribeToNowPaidGivenWithBucketedSize() {
        return (char) (buffer.getByte(offset + SUBSCRIBE_TO_NOW_PAID_GIVEN_WITH_BUCKETED_SIZE_OFFSET) & 0xFF);
    }

    /**
     * Subscribe to WAMR updates with confidence factor
     *
     * @return the character
     */
    public char subscribeToNowWamrWithConfidenceFactor() {
        return (char) (buffer.getByte(offset + SUBSCRIBE_TO_NOW_WAMR_WITH_CONFIDENCE_FACTOR_OFFSET) & 0xFF);
    }

    /**
     * Subscribe to Mid Activity Indicator updates
     *
     * @return the character
     */
    public char subscribeToNowMidActivityIndicator() {
        return (char) (buffer.getByte(offset + SUBSCRIBE_TO_NOW_MID_ACTIVITY_INDICATOR_OFFSET) & 0xFF);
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
        SubscribeToNowDepthOfBook subscribeToNowDepthOfBook = subscribeToNowDepthOfBook();
        if (subscribeToNowDepthOfBook == null) {
            builder.append(", subscribeToNowDepthOfBook=").append(subscribeToNowDepthOfBookRaw());
        }
        else {
            builder.append(", subscribeToNowDepthOfBook=").append(subscribeToNowDepthOfBook.name());
        }
        builder.append(", subscribeToNowPaidGivenWithBucketedSize=").append(subscribeToNowPaidGivenWithBucketedSize());
        builder.append(", subscribeToNowWamrWithConfidenceFactor=").append(subscribeToNowWamrWithConfidenceFactor());
        builder.append(", subscribeToNowMidActivityIndicator=").append(subscribeToNowMidActivityIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
