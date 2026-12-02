package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.IsTransactionEnd;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.StartOrEnd;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the MessageBundleMarker message from the Mdf protocol.
 *
 * <p>
 * This message indicates where a bundle of messages starts or ends.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageBundleMarker extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Bundle Marker";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #startOrEnd()} starts, from the message's start.
     */
    public static final int START_OR_END_OFFSET = 0;

    /**
     * Where {@link #tradeTransactionId()} starts, from the message's start.
     */
    public static final int TRADE_TRANSACTION_ID_OFFSET = 1;

    /**
     * Where {@link #isTransactionEnd()} starts, from the message's start.
     */
    public static final int IS_TRANSACTION_END_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageBundleMarker() {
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
     * Marker: ‘S’ – Start of a message bundle, ‘E’ – End of a message bundle
     *
     * @return the value, or null when the protocol declares none for {@link #startOrEndRaw()}
     */
    public StartOrEnd startOrEnd() {
        return StartOrEnd.get(startOrEndRaw());
    }

    /**
     * Marker: ‘S’ – Start of a message bundle, ‘E’ – End of a message bundle
     *
     * @return the value as it was sent
     */
    public char startOrEndRaw() {
        return (char) (buffer.getByte(offset + START_OR_END_OFFSET) & 0xFF);
    }

    /**
     * The value used to associate bundles of the same transaction. This value will be 0 when the transaction has no trade. The value will be -1 if the channel does not support sub-bundling.
     *
     * @return the value
     */
    public long tradeTransactionId() {
        return Codec.getLongBE(buffer, offset + TRADE_TRANSACTION_ID_OFFSET);
    }

    /**
     * This field will always be set to ‘ ‘ for Start of a message bundle.
     *
     * @return the value, or null when the protocol declares none for {@link #isTransactionEndRaw()}
     */
    public IsTransactionEnd isTransactionEnd() {
        return IsTransactionEnd.get(isTransactionEndRaw());
    }

    /**
     * This field will always be set to ‘ ‘ for Start of a message bundle.
     *
     * @return the value as it was sent
     */
    public char isTransactionEndRaw() {
        return (char) (buffer.getByte(offset + IS_TRANSACTION_END_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StartOrEnd startOrEnd = startOrEnd();
        if (startOrEnd == null) {
            builder.append("startOrEnd=").append(startOrEndRaw());
        }
        else {
            builder.append("startOrEnd=").append(startOrEnd.name());
        }
        builder.append(", tradeTransactionId=").append(tradeTransactionId());
        IsTransactionEnd isTransactionEnd = isTransactionEnd();
        if (isTransactionEnd == null) {
            builder.append(", isTransactionEnd=").append(isTransactionEndRaw());
        }
        else {
            builder.append(", isTransactionEnd=").append(isTransactionEnd.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
