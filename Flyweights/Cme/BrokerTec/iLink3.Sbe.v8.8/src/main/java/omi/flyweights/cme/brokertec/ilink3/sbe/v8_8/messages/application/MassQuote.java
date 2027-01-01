package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MmProtectionReset;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.QuoteEntryOpen;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteEntriesGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteEntriesGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.TextView;

/**
 * Represents the MassQuote message from the iLink3 protocol.
 *
 * <p>
 * Authorized market makers use the Mass Quote message to submit bid/ask pairs and generate two-sided markets for multiple instruments for options.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuote extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 126;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 8;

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
     * Where {@link #quoteReqIdOptional()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 49;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 54;

    /**
     * Where {@link #totNoQuoteEntries()} starts, from the message's start.
     */
    public static final int TOT_NO_QUOTE_ENTRIES_OFFSET = 58;

    /**
     * Where {@link #mmProtectionReset()} starts, from the message's start.
     */
    public static final int MM_PROTECTION_RESET_OFFSET = 59;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 60;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 61;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 62;

    /**
     * Where {@link #future()} starts, from the message's start.
     */
    public static final int FUTURE_OFFSET = 92;

    /**
     * Where {@link #quoteEntryOpen()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_OPEN_OFFSET = 122;

    /**
     * Where {@link #quoteEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 123;

    /**
     * Where {@link #quoteEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 125;

    /**
     * Where {@link #quoteEntriesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUP_OFFSET = 126;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView reservedView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView futureView = new TextView(30, (byte) '\u0000', false, true);

    private final QuoteEntriesGroupList quoteEntriesGroupList = new QuoteEntriesGroupList();

    private int quoteEntriesGroupStart;

    private int quoteEntriesGroupCount;

    private int quoteEntriesGroupStride;

    private int quoteEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuote() {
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

        at = QUOTE_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteEntriesGroupsNumInGroup();
        stride = quoteEntriesGroupsBlockLength();
        if (stride < QuoteEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote states its Quote Entries Group entries are " + stride + " bytes, fewer than the " + QuoteEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteEntriesGroupStart = (int) at;
        quoteEntriesGroupCount = (int) count;
        quoteEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteEntriesGroupEnd = (int) at;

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
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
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
     * Unique identifier for quote request being responded to
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqIdOptional() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OPTIONAL_OFFSET);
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
     * Unique identifier for mass quote populated by the client system
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getIntLE(buffer, offset + QUOTE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of quotes for the quote set across all messages. Should be the sum of all NoQuoteEntries in each message that has repeating quotes that are part of the same quote set. Required if NoQuoteEntries &gt; 0. Since fragmentation is not supported in practice this will always be equal to the value of NoQuoteEntries
     *
     * @return the value
     */
    public short totNoQuoteEntries() {
        return (short) (buffer.getByte(offset + TOT_NO_QUOTE_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * When market maker protection is triggered CME will not accept any new quotes from the market maker for that product group until it receives a mass quote message with the MMProtectionReset flag set to true
     *
     * @return the value, or null when the protocol declares none for {@link #mmProtectionResetRaw()}
     */
    public MmProtectionReset mmProtectionReset() {
        return MmProtectionReset.get(mmProtectionResetRaw());
    }

    /**
     * When market maker protection is triggered CME will not accept any new quotes from the market maker for that product group until it receives a mass quote message with the MMProtectionReset flag set to true
     *
     * @return the value as it was sent
     */
    public short mmProtectionResetRaw() {
        return (short) (buffer.getByte(offset + MM_PROTECTION_RESET_OFFSET) & 0xFF);
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value as it was sent
     */
    public short liquidityFlagRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleTypeRaw()}
     */
    public ShortSaleType shortSaleType() {
        return ShortSaleType.get(shortSaleTypeRaw());
    }

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value as it was sent
     */
    public short shortSaleTypeRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView future() {
        return futureView.wrap(buffer, offset + FUTURE_OFFSET);
    }

    /**
     * A boolean value indicating if new quotes should be rejected for the sender comp for whom quotes are being cancelled on behalf; also to be used to reset such a block on mass quotes being sent by the blocked sender comp
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryOpenRaw()}
     */
    public QuoteEntryOpen quoteEntryOpen() {
        return QuoteEntryOpen.get(quoteEntryOpenRaw());
    }

    /**
     * A boolean value indicating if new quotes should be rejected for the sender comp for whom quotes are being cancelled on behalf; also to be used to reset such a block on mass quotes being sent by the blocked sender comp
     *
     * @return the value as it was sent
     */
    public short quoteEntryOpenRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_OPEN_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int quoteEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short quoteEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The number of quoute entries for a quote set
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteEntriesGroupsNumInGroup()} counts
     */
    public QuoteEntriesGroupList quoteEntriesGroup() {
        return quoteEntriesGroupList.wrap(buffer, offset + quoteEntriesGroupStart, quoteEntriesGroupCount, quoteEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", senderId=").append(senderId());
        builder.append(", quoteReqIdOptional=").append(Long.toUnsignedString(quoteReqIdOptional()));
        builder.append(", location=").append(location());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", totNoQuoteEntries=").append(totNoQuoteEntries());
        MmProtectionReset mmProtectionReset = mmProtectionReset();
        if (mmProtectionReset == null) {
            builder.append(", mmProtectionReset=").append(mmProtectionResetRaw());
        }
        else {
            builder.append(", mmProtectionReset=").append(mmProtectionReset.name());
        }
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        ShortSaleType shortSaleType = shortSaleType();
        if (shortSaleType == null) {
            builder.append(", shortSaleType=").append(shortSaleTypeRaw());
        }
        else {
            builder.append(", shortSaleType=").append(shortSaleType.name());
        }
        builder.append(", reserved=").append(reserved());
        builder.append(", future=").append(future());
        QuoteEntryOpen quoteEntryOpen = quoteEntryOpen();
        if (quoteEntryOpen == null) {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpenRaw());
        }
        else {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpen.name());
        }
        builder.append(", quoteEntriesGroupsBlockLength=").append(quoteEntriesGroupsBlockLength());
        builder.append(", quoteEntriesGroupsNumInGroup=").append(quoteEntriesGroupsNumInGroup());
        builder.append(", quoteEntriesGroup=[");
        QuoteEntriesGroupList entries = quoteEntriesGroup();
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
