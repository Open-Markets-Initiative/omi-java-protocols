package omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.enums.SecurityUpdateAction;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.IndicesEventsGroupEntry;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.IndicesEventsGroupList;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.InstAttribGroupEntry;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.groups.InstAttribGroupList;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Codec;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.DecodeException;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Message;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.TextView;

/**
 * Represents the MdInstrumentDefinitionIndices message from the Streamlined protocol.
 *
 * <p>
 * MDInstrumentDefinitionIndices
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdInstrumentDefinitionIndices extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Instrument Definition Indices";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 71;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #product()} starts, from the message's start.
     */
    public static final int PRODUCT_OFFSET = 50;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 51;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 55;

    /**
     * Where {@link #securityUpdateAction()} starts, from the message's start.
     */
    public static final int SECURITY_UPDATE_ACTION_OFFSET = 58;

    /**
     * Where {@link #mdFeedType()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPE_OFFSET = 59;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 61;

    /**
     * Where {@link #instAttribGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INST_ATTRIB_GROUPS_BLOCK_LENGTH_OFFSET = 63;

    /**
     * Where {@link #instAttribGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INST_ATTRIB_GROUPS_NUM_IN_GROUP_OFFSET = 65;

    /**
     * Where {@link #instAttribGroup()} starts, from the message's start.
     */
    public static final int INST_ATTRIB_GROUP_OFFSET = 67;

    private final TextView symbolView = new TextView(50, (byte) '\u0000', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView mdFeedTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final InstAttribGroupList instAttribGroupList = new InstAttribGroupList();

    private final IndicesEventsGroupList indicesEventsGroupList = new IndicesEventsGroupList();

    private int instAttribGroupStart;

    private int instAttribGroupCount;

    private int instAttribGroupStride;

    private int instAttribGroupEnd;

    private int indicesEventsGroupStart;

    private int indicesEventsGroupCount;

    private int indicesEventsGroupStride;

    private int indicesEventsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdInstrumentDefinitionIndices() {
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

        at = INST_ATTRIB_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = instAttribGroupsNumInGroup();
        stride = instAttribGroupsBlockLength();
        if (stride < InstAttribGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Indices states its Inst Attrib Group entries are " + stride + " bytes, fewer than the " + InstAttribGroupEntry.BYTE_LENGTH + " this library reads");
        }
        instAttribGroupStart = (int) at;
        instAttribGroupCount = (int) count;
        instAttribGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instAttribGroupEnd = (int) at;

        at = instAttribGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = indicesEventsGroupsNumInGroup();
        stride = indicesEventsGroupsBlockLength();
        if (stride < IndicesEventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Instrument Definition Indices states its Indices Events Group entries are " + stride + " bytes, fewer than the " + IndicesEventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        indicesEventsGroupStart = (int) at;
        indicesEventsGroupCount = (int) count;
        indicesEventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        indicesEventsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Instrument Name or Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Indicates the type of product the instrument is associated with in the message
     *
     * @return the value
     */
    public byte product() {
        return buffer.getByte(offset + PRODUCT_OFFSET);
    }

    /**
     * Market used to help identify an instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Market used to help identify an instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the currency for the instrument traded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Identifies the currency for the instrument traded.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Included on the message when a modification or deletion occurs.
     *
     * @return the value, or null when the protocol declares none for {@link #securityUpdateActionRaw()}
     */
    public SecurityUpdateAction securityUpdateAction() {
        return SecurityUpdateAction.get(securityUpdateActionRaw());
    }

    /**
     * Included on the message when a modification or deletion occurs.
     *
     * @return the value as it was sent
     */
    public char securityUpdateActionRaw() {
        return (char) (buffer.getByte(offset + SECURITY_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdFeedType() {
        return mdFeedTypeView.wrap(buffer, offset + MD_FEED_TYPE_OFFSET);
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdFeedTypeRaw() {
        return (Codec.getShortBE(buffer, offset + MD_FEED_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * This value indicates the channel ID as defined in the XML configuration file.
     *
     * @return the value
     */
    public int applId() {
        return Codec.getShortLE(buffer, offset + APPL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int instAttribGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INST_ATTRIB_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int instAttribGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + INST_ATTRIB_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int indicesEventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfIndicesEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfIndicesEventsGroupsBlockLength() {
        return instAttribGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int indicesEventsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfIndicesEventsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfIndicesEventsGroupsNumInGroup() {
        return instAttribGroupEnd + 2;
    }

    /**
     * Number of repeating InstrAttribType entries.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #instAttribGroupsNumInGroup()} counts
     */
    public InstAttribGroupList instAttribGroup() {
        return instAttribGroupList.wrap(buffer, offset + instAttribGroupStart, instAttribGroupCount, instAttribGroupStride);
    }

    /**
     * Number of repeating EventType entries.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #indicesEventsGroupsNumInGroup()} counts
     */
    public IndicesEventsGroupList indicesEventsGroup() {
        return indicesEventsGroupList.wrap(buffer, offset + indicesEventsGroupStart, indicesEventsGroupCount, indicesEventsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", product=").append(product());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", currency=").append(currency());
        SecurityUpdateAction securityUpdateAction = securityUpdateAction();
        if (securityUpdateAction == null) {
            builder.append(", securityUpdateAction=").append(securityUpdateActionRaw());
        }
        else {
            builder.append(", securityUpdateAction=").append(securityUpdateAction.name());
        }
        builder.append(", mdFeedType=").append(mdFeedType());
        builder.append(", applId=").append(applId());
        builder.append(", instAttribGroupsBlockLength=").append(instAttribGroupsBlockLength());
        builder.append(", instAttribGroupsNumInGroup=").append(instAttribGroupsNumInGroup());
        builder.append(", indicesEventsGroupsBlockLength=").append(indicesEventsGroupsBlockLength());
        builder.append(", indicesEventsGroupsNumInGroup=").append(indicesEventsGroupsNumInGroup());
        builder.append(", instAttribGroup=[");
        InstAttribGroupList entries = instAttribGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", indicesEventsGroup=[");
        IndicesEventsGroupList entries1 = indicesEventsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
