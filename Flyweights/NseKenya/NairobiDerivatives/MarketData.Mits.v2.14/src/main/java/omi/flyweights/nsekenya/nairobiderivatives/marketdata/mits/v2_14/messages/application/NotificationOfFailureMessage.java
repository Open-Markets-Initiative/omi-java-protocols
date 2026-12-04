package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums.FailureNoticeIdentifier;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Codec;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Flyweight;
import omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;

/**
 * Represents the NotificationOfFailureMessage message from the MarketData protocol.
 *
 * <p>
 * Sent on the failure or the recovery of the exchange trading system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NotificationOfFailureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Notification Of Failure Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #failureNoticeIdentifier()} starts, from the message's start.
     */
    public static final int FAILURE_NOTICE_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketNumberI()} starts, from the message's start.
     */
    public static final int MARKET_NUMBER_I_OFFSET = 4;

    /**
     * Where {@link #marketShardNumberI()} starts, from the message's start.
     */
    public static final int MARKET_SHARD_NUMBER_I_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NotificationOfFailureMessage() {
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
     * Identifier to identify if a market shard has failed or recovered.
     *
     * @return the value, or null when the protocol declares none for {@link #failureNoticeIdentifierRaw()}
     */
    public FailureNoticeIdentifier failureNoticeIdentifier() {
        return FailureNoticeIdentifier.get(failureNoticeIdentifierRaw());
    }

    /**
     * Identifier to identify if a market shard has failed or recovered.
     *
     * @return the value as it was sent
     */
    public int failureNoticeIdentifierRaw() {
        return Codec.getIntLE(buffer, offset + FAILURE_NOTICE_IDENTIFIER_OFFSET);
    }

    /**
     * Indicates the market number on which an announcement was generated.
     *
     * @return the value
     */
    public int marketNumberI() {
        return Codec.getIntLE(buffer, offset + MARKET_NUMBER_I_OFFSET);
    }

    /**
     * Indicates the market shard number on which you would like to re-request data from.
     *
     * @return the value
     */
    public int marketShardNumberI() {
        return Codec.getIntLE(buffer, offset + MARKET_SHARD_NUMBER_I_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        FailureNoticeIdentifier failureNoticeIdentifier = failureNoticeIdentifier();
        if (failureNoticeIdentifier == null) {
            builder.append("failureNoticeIdentifier=").append(failureNoticeIdentifierRaw());
        }
        else {
            builder.append("failureNoticeIdentifier=").append(failureNoticeIdentifier.name());
        }
        builder.append(", marketNumberI=").append(marketNumberI());
        builder.append(", marketShardNumberI=").append(marketShardNumberI());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
