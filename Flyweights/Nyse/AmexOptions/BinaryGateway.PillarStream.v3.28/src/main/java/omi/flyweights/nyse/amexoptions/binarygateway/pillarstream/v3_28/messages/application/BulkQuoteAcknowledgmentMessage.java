package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.SelfTradeTypeU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.groups.QuoteAckWithIdGroupEntry;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.groups.QuoteAckWithIdGroupList;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.TextView;

/**
 * Represents the BulkQuoteAcknowledgmentMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Bulk Quote Acknowledgment Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkQuoteAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Quote Acknowledgment Message";

    /**
     * The least length of the message in bytes, with no Quote Ack With Id Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 41;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 12;

    /**
     * Where {@link #subId()} starts, from the message's start.
     */
    public static final int SUB_ID_OFFSET = 22;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 26;

    /**
     * Where {@link #bitfieldFlowIndicator()} starts, from the message's start.
     */
    public static final int BITFIELD_FLOW_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #selfTradeTypeU()} starts, from the message's start.
     */
    public static final int SELF_TRADE_TYPE_U_OFFSET = 35;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 36;

    /**
     * Where {@link #repeatingGroups()} starts, from the message's start.
     */
    public static final int REPEATING_GROUPS_OFFSET = 40;

    /**
     * Where {@link #quoteAckWithIdGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_WITH_ID_GROUP_OFFSET = 41;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView subIdView = new TextView(4, (byte) '\u0000', false, true);

    private final QuoteAckWithIdGroupList quoteAckWithIdGroupList = new QuoteAckWithIdGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkQuoteAcknowledgmentMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Ack With Id Group entries as {@link #repeatingGroups()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_ACK_WITH_ID_GROUP_OFFSET + (long) repeatingGroups() * QuoteAckWithIdGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * Customer-defined sub-identifier applied to all repeating group entries for STP
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subId() {
        return subIdView.wrap(buffer, offset + SUB_ID_OFFSET);
    }

    /**
     * Customer-defined sub-identifier applied to all repeating group entries for STP
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subIdRaw() {
        return (Codec.getIntBE(buffer, offset + SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Indicates whether the inbound message was throttled
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitfieldFlowIndicator() {
        return buffer.getByte(offset + BITFIELD_FLOW_INDICATOR_OFFSET);
    }

    /**
     * Indicates if inbound message was throttled
     *
     * @return bit 0 of {@link #bitfieldFlowIndicator()}
     */
    public boolean bitfieldFlowIndicatorThrottled() {
        return (bitfieldFlowIndicator() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 1 through 7 of {@link #bitfieldFlowIndicator()}
     */
    public int bitfieldFlowIndicatorUnused() {
        return (int) ((bitfieldFlowIndicator() >>> 1) & 0x7FL);
    }

    /**
     * Self-trade prevention setting applied to all quotes in the message
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradeTypeURaw()}
     */
    public SelfTradeTypeU selfTradeTypeU() {
        return SelfTradeTypeU.get(selfTradeTypeURaw());
    }

    /**
     * Self-trade prevention setting applied to all quotes in the message
     *
     * @return the value as it was sent
     */
    public short selfTradeTypeURaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_TYPE_U_OFFSET) & 0xFF);
    }

    /**
     * User-defined takedown group applied to all quotes in the message
     *
     * @return the value
     */
    public long groupId() {
        return Codec.getIntLE(buffer, offset + GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of repeating quote acknowledgement groups included
     *
     * @return the value
     */
    public short repeatingGroups() {
        return (short) (buffer.getByte(offset + REPEATING_GROUPS_OFFSET) & 0xFF);
    }

    /**
     * Quote acknowledgment structure including OrderID for Bulk Quote acknowledgments
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #repeatingGroups()} counts
     */
    public QuoteAckWithIdGroupList quoteAckWithIdGroup() {
        return quoteAckWithIdGroupList.wrap(buffer, offset + QUOTE_ACK_WITH_ID_GROUP_OFFSET, (int) repeatingGroups());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        builder.append(", mpid=").append(mpid());
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", subId=").append(subId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", bitfieldFlowIndicator=").append(bitfieldFlowIndicator());
        SelfTradeTypeU selfTradeTypeU = selfTradeTypeU();
        if (selfTradeTypeU == null) {
            builder.append(", selfTradeTypeU=").append(selfTradeTypeURaw());
        }
        else {
            builder.append(", selfTradeTypeU=").append(selfTradeTypeU.name());
        }
        builder.append(", groupId=").append(groupId());
        builder.append(", repeatingGroups=").append(repeatingGroups());
        builder.append(", quoteAckWithIdGroup=[");
        QuoteAckWithIdGroupList entries = quoteAckWithIdGroup();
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
