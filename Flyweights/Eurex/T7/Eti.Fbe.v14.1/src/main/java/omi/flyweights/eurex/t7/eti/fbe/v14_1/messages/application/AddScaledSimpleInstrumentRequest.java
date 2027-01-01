package omi.flyweights.eurex.t7.eti.fbe.v14_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.MultilegModel;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.TextView;

/**
 * Represents the AddScaledSimpleInstrumentRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddScaledSimpleInstrumentRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Scaled Simple Instrument Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 274;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #relatedSecurityId()} starts, from the message's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 26;

    /**
     * Where {@link #quantityScalingFactor()} starts, from the message's start.
     */
    public static final int QUANTITY_SCALING_FACTOR_OFFSET = 30;

    /**
     * Where {@link #multilegModel()} starts, from the message's start.
     */
    public static final int MULTILEG_MODEL_OFFSET = 32;

    /**
     * Where {@link #displayNameAlias()} starts, from the message's start.
     */
    public static final int DISPLAY_NAME_ALIAS_OFFSET = 33;

    /**
     * Where {@link #periodAlias()} starts, from the message's start.
     */
    public static final int PERIOD_ALIAS_OFFSET = 223;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView displayNameAliasView = new TextView(190, (byte) ' ', false, true);

    private final TextView periodAliasView = new TextView(45, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddScaledSimpleInstrumentRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Security Id
     *
     * @return the value
     */
    public long relatedSecurityId() {
        return Codec.getLongLE(buffer, offset + RELATED_SECURITY_ID_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Quantity Scaling Factor
     *
     * @return the value
     */
    public int quantityScalingFactor() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SCALING_FACTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Multileg Model
     *
     * @return the value, or null when the protocol declares none for {@link #multilegModelRaw()}
     */
    public MultilegModel multilegModel() {
        return MultilegModel.get(multilegModelRaw());
    }

    /**
     * Multileg Model
     *
     * @return the value as it was sent
     */
    public short multilegModelRaw() {
        return (short) (buffer.getByte(offset + MULTILEG_MODEL_OFFSET) & 0xFF);
    }

    /**
     * Display Name Alias
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView displayNameAlias() {
        return displayNameAliasView.wrap(buffer, offset + DISPLAY_NAME_ALIAS_OFFSET);
    }

    /**
     * Period Alias
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView periodAlias() {
        return periodAliasView.wrap(buffer, offset + PERIOD_ALIAS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", relatedSecurityId=").append(relatedSecurityId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", quantityScalingFactor=").append(quantityScalingFactor());
        MultilegModel multilegModel = multilegModel();
        if (multilegModel == null) {
            builder.append(", multilegModel=").append(multilegModelRaw());
        }
        else {
            builder.append(", multilegModel=").append(multilegModel.name());
        }
        builder.append(", displayNameAlias=").append(displayNameAlias());
        builder.append(", periodAlias=").append(periodAlias());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
