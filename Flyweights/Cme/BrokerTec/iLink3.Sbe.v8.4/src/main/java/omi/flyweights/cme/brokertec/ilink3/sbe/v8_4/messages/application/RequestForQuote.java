package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums.QuoteType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.groups.RelatedSymGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.groups.RelatedSymGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.types.TextView;

/**
 * Represents the RequestForQuote message from the iLink3 protocol.
 *
 * <p>
 * The Request for Quote message generates a Request for Quote to solicit a quote on an instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestForQuote extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request For Quote";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 58;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 8;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 17;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 21;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 41;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 49;

    /**
     * Where {@link #quoteType()} starts, from the message's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 54;

    /**
     * Where {@link #relatedSymGroupsBlockLength()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET = 55;

    /**
     * Where {@link #relatedSymGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET = 57;

    /**
     * Where {@link #relatedSymGroup()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUP_OFFSET = 58;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final RelatedSymGroupList relatedSymGroupList = new RelatedSymGroupList();

    private int relatedSymGroupStart;

    private int relatedSymGroupCount;

    private int relatedSymGroupStride;

    private int relatedSymGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestForQuote() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = RELATED_SYM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = relatedSymGroupsNumInGroup();
        stride = relatedSymGroupsBlockLength();
        if (stride < RelatedSymGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Request For Quote states its Related Sym Group entries are " + stride + " bytes, fewer than the " + RelatedSymGroupEntry.BYTE_LENGTH + " this library reads");
        }
        relatedSymGroupStart = (int) at;
        relatedSymGroupCount = (int) count;
        relatedSymGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        relatedSymGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Unique identifier for quote request message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqId() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Type of quote requested
     *
     * @return the value, or null when the protocol declares none for {@link #quoteTypeRaw()}
     */
    public QuoteType quoteType() {
        return QuoteType.get(quoteTypeRaw());
    }

    /**
     * Type of quote requested
     *
     * @return the value as it was sent
     */
    public short quoteTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int relatedSymGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short relatedSymGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Specifies the number of repeating symbols specified.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #relatedSymGroupsNumInGroup()} counts
     */
    public RelatedSymGroupList relatedSymGroup() {
        return relatedSymGroupList.wrap(buffer, offset + relatedSymGroupStart, relatedSymGroupCount, relatedSymGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", quoteReqId=").append(Long.toUnsignedString(quoteReqId()));
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", senderId=").append(senderId());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", location=").append(location());
        QuoteType quoteType = quoteType();
        if (quoteType == null) {
            builder.append(", quoteType=").append(quoteTypeRaw());
        }
        else {
            builder.append(", quoteType=").append(quoteType.name());
        }
        builder.append(", relatedSymGroupsBlockLength=").append(relatedSymGroupsBlockLength());
        builder.append(", relatedSymGroupsNumInGroup=").append(relatedSymGroupsNumInGroup());
        builder.append(", relatedSymGroup=[");
        RelatedSymGroupList entries = relatedSymGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
