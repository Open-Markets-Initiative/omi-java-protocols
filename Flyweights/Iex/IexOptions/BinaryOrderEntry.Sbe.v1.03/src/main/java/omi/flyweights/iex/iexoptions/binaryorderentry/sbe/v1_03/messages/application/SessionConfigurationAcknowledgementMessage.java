package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CancelOnDisconnect;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.DefaultAttributedQuote;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.DefaultCancelInsteadOfSlide;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.OrderUnsolicitedAckSubscription;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.QuoteUnsolicitedAckSubscription;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.UserSessionStatus;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.UserSessionType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the SessionConfigurationAcknowledgementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * SessionConfigurationAcknowledgementMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionConfigurationAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Configuration Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #userSessionType()} starts, from the message's start.
     */
    public static final int USER_SESSION_TYPE_OFFSET = 8;

    /**
     * Where {@link #userSessionStatus()} starts, from the message's start.
     */
    public static final int USER_SESSION_STATUS_OFFSET = 9;

    /**
     * Where {@link #member()} starts, from the message's start.
     */
    public static final int MEMBER_OFFSET = 10;

    /**
     * Where {@link #defaultMpid()} starts, from the message's start.
     */
    public static final int DEFAULT_MPID_OFFSET = 18;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 22;

    /**
     * Where {@link #cancelOnDisconnect()} starts, from the message's start.
     */
    public static final int CANCEL_ON_DISCONNECT_OFFSET = 26;

    /**
     * Where {@link #aiqDefault()} starts, from the message's start.
     */
    public static final int AIQ_DEFAULT_OFFSET = 27;

    /**
     * Where {@link #orderUnsolicitedAckSubscription()} starts, from the message's start.
     */
    public static final int ORDER_UNSOLICITED_ACK_SUBSCRIPTION_OFFSET = 30;

    /**
     * Where {@link #quoteUnsolicitedAckSubscription()} starts, from the message's start.
     */
    public static final int QUOTE_UNSOLICITED_ACK_SUBSCRIPTION_OFFSET = 31;

    /**
     * Where {@link #defaultAttributedQuote()} starts, from the message's start.
     */
    public static final int DEFAULT_ATTRIBUTED_QUOTE_OFFSET = 32;

    /**
     * Where {@link #defaultCancelInsteadOfSlide()} starts, from the message's start.
     */
    public static final int DEFAULT_CANCEL_INSTEAD_OF_SLIDE_OFFSET = 33;

    /**
     * Where {@link #tradingRingOptional()} starts, from the message's start.
     */
    public static final int TRADING_RING_OPTIONAL_OFFSET = 34;

    private final TextView memberView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView defaultMpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqDefaultView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionConfigurationAcknowledgementMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * userSessionType
     *
     * @return the value, or null when the protocol declares none for {@link #userSessionTypeRaw()}
     */
    public UserSessionType userSessionType() {
        return UserSessionType.get(userSessionTypeRaw());
    }

    /**
     * userSessionType
     *
     * @return the value as it was sent
     */
    public byte userSessionTypeRaw() {
        return buffer.getByte(offset + USER_SESSION_TYPE_OFFSET);
    }

    /**
     * userSessionStatus
     *
     * @return the value, or null when the protocol declares none for {@link #userSessionStatusRaw()}
     */
    public UserSessionStatus userSessionStatus() {
        return UserSessionStatus.get(userSessionStatusRaw());
    }

    /**
     * userSessionStatus
     *
     * @return the value as it was sent
     */
    public byte userSessionStatusRaw() {
        return buffer.getByte(offset + USER_SESSION_STATUS_OFFSET);
    }

    /**
     * member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView member() {
        return memberView.wrap(buffer, offset + MEMBER_OFFSET);
    }

    /**
     * member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberRaw() {
        return Codec.getLongBE(buffer, offset + MEMBER_OFFSET);
    }

    /**
     * defaultMpid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultMpid() {
        return defaultMpidView.wrap(buffer, offset + DEFAULT_MPID_OFFSET);
    }

    /**
     * defaultMpid
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long defaultMpidRaw() {
        return (Codec.getIntBE(buffer, offset + DEFAULT_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * mic
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * cancelOnDisconnect
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOnDisconnectRaw()}
     */
    public CancelOnDisconnect cancelOnDisconnect() {
        return CancelOnDisconnect.get(cancelOnDisconnectRaw());
    }

    /**
     * cancelOnDisconnect
     *
     * @return the value as it was sent
     */
    public byte cancelOnDisconnectRaw() {
        return buffer.getByte(offset + CANCEL_ON_DISCONNECT_OFFSET);
    }

    /**
     * aiqDefault
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aiqDefault() {
        return aiqDefaultView.wrap(buffer, offset + AIQ_DEFAULT_OFFSET);
    }

    /**
     * aiqDefault
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aiqDefaultRaw() {
        return Codec.getUnsigned3BE(buffer, offset + AIQ_DEFAULT_OFFSET);
    }

    /**
     * orderUnsolicitedAckSubscription
     *
     * @return the value, or null when the protocol declares none for {@link #orderUnsolicitedAckSubscriptionRaw()}
     */
    public OrderUnsolicitedAckSubscription orderUnsolicitedAckSubscription() {
        return OrderUnsolicitedAckSubscription.get(orderUnsolicitedAckSubscriptionRaw());
    }

    /**
     * orderUnsolicitedAckSubscription
     *
     * @return the value as it was sent
     */
    public short orderUnsolicitedAckSubscriptionRaw() {
        return (short) (buffer.getByte(offset + ORDER_UNSOLICITED_ACK_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * quoteUnsolicitedAckSubscription
     *
     * @return the value, or null when the protocol declares none for {@link #quoteUnsolicitedAckSubscriptionRaw()}
     */
    public QuoteUnsolicitedAckSubscription quoteUnsolicitedAckSubscription() {
        return QuoteUnsolicitedAckSubscription.get(quoteUnsolicitedAckSubscriptionRaw());
    }

    /**
     * quoteUnsolicitedAckSubscription
     *
     * @return the value as it was sent
     */
    public short quoteUnsolicitedAckSubscriptionRaw() {
        return (short) (buffer.getByte(offset + QUOTE_UNSOLICITED_ACK_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * defaultAttributedQuote
     *
     * @return the value, or null when the protocol declares none for {@link #defaultAttributedQuoteRaw()}
     */
    public DefaultAttributedQuote defaultAttributedQuote() {
        return DefaultAttributedQuote.get(defaultAttributedQuoteRaw());
    }

    /**
     * defaultAttributedQuote
     *
     * @return the value as it was sent
     */
    public byte defaultAttributedQuoteRaw() {
        return buffer.getByte(offset + DEFAULT_ATTRIBUTED_QUOTE_OFFSET);
    }

    /**
     * defaultCancelInsteadOfSlide
     *
     * @return the value, or null when the protocol declares none for {@link #defaultCancelInsteadOfSlideRaw()}
     */
    public DefaultCancelInsteadOfSlide defaultCancelInsteadOfSlide() {
        return DefaultCancelInsteadOfSlide.get(defaultCancelInsteadOfSlideRaw());
    }

    /**
     * defaultCancelInsteadOfSlide
     *
     * @return the value as it was sent
     */
    public short defaultCancelInsteadOfSlideRaw() {
        return (short) (buffer.getByte(offset + DEFAULT_CANCEL_INSTEAD_OF_SLIDE_OFFSET) & 0xFF);
    }

    /**
     * tradingRing
     *
     * @return the value
     */
    public byte tradingRingOptional() {
        return buffer.getByte(offset + TRADING_RING_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        UserSessionType userSessionType = userSessionType();
        if (userSessionType == null) {
            builder.append(", userSessionType=").append(userSessionTypeRaw());
        }
        else {
            builder.append(", userSessionType=").append(userSessionType.name());
        }
        UserSessionStatus userSessionStatus = userSessionStatus();
        if (userSessionStatus == null) {
            builder.append(", userSessionStatus=").append(userSessionStatusRaw());
        }
        else {
            builder.append(", userSessionStatus=").append(userSessionStatus.name());
        }
        builder.append(", member=").append(member());
        builder.append(", defaultMpid=").append(defaultMpid());
        builder.append(", mic=").append(mic());
        CancelOnDisconnect cancelOnDisconnect = cancelOnDisconnect();
        if (cancelOnDisconnect == null) {
            builder.append(", cancelOnDisconnect=").append(cancelOnDisconnectRaw());
        }
        else {
            builder.append(", cancelOnDisconnect=").append(cancelOnDisconnect.name());
        }
        builder.append(", aiqDefault=").append(aiqDefault());
        OrderUnsolicitedAckSubscription orderUnsolicitedAckSubscription = orderUnsolicitedAckSubscription();
        if (orderUnsolicitedAckSubscription == null) {
            builder.append(", orderUnsolicitedAckSubscription=").append(orderUnsolicitedAckSubscriptionRaw());
        }
        else {
            builder.append(", orderUnsolicitedAckSubscription=").append(orderUnsolicitedAckSubscription.name());
        }
        QuoteUnsolicitedAckSubscription quoteUnsolicitedAckSubscription = quoteUnsolicitedAckSubscription();
        if (quoteUnsolicitedAckSubscription == null) {
            builder.append(", quoteUnsolicitedAckSubscription=").append(quoteUnsolicitedAckSubscriptionRaw());
        }
        else {
            builder.append(", quoteUnsolicitedAckSubscription=").append(quoteUnsolicitedAckSubscription.name());
        }
        DefaultAttributedQuote defaultAttributedQuote = defaultAttributedQuote();
        if (defaultAttributedQuote == null) {
            builder.append(", defaultAttributedQuote=").append(defaultAttributedQuoteRaw());
        }
        else {
            builder.append(", defaultAttributedQuote=").append(defaultAttributedQuote.name());
        }
        DefaultCancelInsteadOfSlide defaultCancelInsteadOfSlide = defaultCancelInsteadOfSlide();
        if (defaultCancelInsteadOfSlide == null) {
            builder.append(", defaultCancelInsteadOfSlide=").append(defaultCancelInsteadOfSlideRaw());
        }
        else {
            builder.append(", defaultCancelInsteadOfSlide=").append(defaultCancelInsteadOfSlide.name());
        }
        builder.append(", tradingRingOptional=").append(tradingRingOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
