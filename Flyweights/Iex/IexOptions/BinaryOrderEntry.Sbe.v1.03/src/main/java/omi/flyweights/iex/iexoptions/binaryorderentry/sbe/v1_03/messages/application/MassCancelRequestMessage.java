package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckStyleMassCancelAckStyle;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.BulkAction;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.MpidFilter;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the MassCancelRequestMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * MassCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #marketParticipantIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #sendTime()} starts, from the message's start.
     */
    public static final int SEND_TIME_OFFSET = 16;

    /**
     * Where {@link #ackStyleMassCancelAckStyle()} starts, from the message's start.
     */
    public static final int ACK_STYLE_MASS_CANCEL_ACK_STYLE_OFFSET = 24;

    /**
     * Where {@link #mpidFilter()} starts, from the message's start.
     */
    public static final int MPID_FILTER_OFFSET = 25;

    /**
     * Where {@link #bulkAction()} starts, from the message's start.
     */
    public static final int BULK_ACTION_OFFSET = 26;

    private final TextView marketParticipantIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRequestMessage() {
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
     * underlyingId
     *
     * @return the value
     */
    public long underlyingIdOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantIdOptional() {
        return marketParticipantIdOptionalView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * sendTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendTime() {
        return Codec.getLongLE(buffer, offset + SEND_TIME_OFFSET);
    }

    /**
     * ackStyle
     *
     * @return the value, or null when the protocol declares none for {@link #ackStyleMassCancelAckStyleRaw()}
     */
    public AckStyleMassCancelAckStyle ackStyleMassCancelAckStyle() {
        return AckStyleMassCancelAckStyle.get(ackStyleMassCancelAckStyleRaw());
    }

    /**
     * ackStyle
     *
     * @return the value as it was sent
     */
    public short ackStyleMassCancelAckStyleRaw() {
        return (short) (buffer.getByte(offset + ACK_STYLE_MASS_CANCEL_ACK_STYLE_OFFSET) & 0xFF);
    }

    /**
     * mpidFilter
     *
     * @return the value, or null when the protocol declares none for {@link #mpidFilterRaw()}
     */
    public MpidFilter mpidFilter() {
        return MpidFilter.get(mpidFilterRaw());
    }

    /**
     * mpidFilter
     *
     * @return the value as it was sent
     */
    public short mpidFilterRaw() {
        return (short) (buffer.getByte(offset + MPID_FILTER_OFFSET) & 0xFF);
    }

    /**
     * bulkAction
     *
     * @return the value, or null when the protocol declares none for {@link #bulkActionRaw()}
     */
    public BulkAction bulkAction() {
        return BulkAction.get(bulkActionRaw());
    }

    /**
     * bulkAction
     *
     * @return the value as it was sent
     */
    public short bulkActionRaw() {
        return (short) (buffer.getByte(offset + BULK_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantIdOptional=").append(marketParticipantIdOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", sendTime=").append(sendTime());
        AckStyleMassCancelAckStyle ackStyleMassCancelAckStyle = ackStyleMassCancelAckStyle();
        if (ackStyleMassCancelAckStyle == null) {
            builder.append(", ackStyleMassCancelAckStyle=").append(ackStyleMassCancelAckStyleRaw());
        }
        else {
            builder.append(", ackStyleMassCancelAckStyle=").append(ackStyleMassCancelAckStyle.name());
        }
        MpidFilter mpidFilter = mpidFilter();
        if (mpidFilter == null) {
            builder.append(", mpidFilter=").append(mpidFilterRaw());
        }
        else {
            builder.append(", mpidFilter=").append(mpidFilter.name());
        }
        BulkAction bulkAction = bulkAction();
        if (bulkAction == null) {
            builder.append(", bulkAction=").append(bulkActionRaw());
        }
        else {
            builder.append(", bulkAction=").append(bulkAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
