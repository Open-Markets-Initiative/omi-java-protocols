package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.PriceValidityCheckType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.QuoteSizeType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.StpcFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEntryGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEntryGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the MassQuoteRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Request";

    /**
     * The least length of the message in bytes, with no Quote Entry Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 90;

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
     * Where {@link #senderLocationId()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 18;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 26;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 34;

    /**
     * Where {@link #regulatoryId()} starts, from the message's start.
     */
    public static final int REGULATORY_ID_OFFSET = 38;

    /**
     * Where {@link #enrichmentRuleId()} starts, from the message's start.
     */
    public static final int ENRICHMENT_RULE_ID_OFFSET = 42;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 44;

    /**
     * Where {@link #priceValidityCheckType()} starts, from the message's start.
     */
    public static final int PRICE_VALIDITY_CHECK_TYPE_OFFSET = 45;

    /**
     * Where {@link #quoteSizeType()} starts, from the message's start.
     */
    public static final int QUOTE_SIZE_TYPE_OFFSET = 46;

    /**
     * Where {@link #stpcFlag()} starts, from the message's start.
     */
    public static final int STPC_FLAG_OFFSET = 47;

    /**
     * Where {@link #noQuoteEntries()} starts, from the message's start.
     */
    public static final int NO_QUOTE_ENTRIES_OFFSET = 48;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 49;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 65;

    /**
     * Where {@link #cpCode()} starts, from the message's start.
     */
    public static final int CP_CODE_OFFSET = 77;

    /**
     * Where {@link #quoteEntryGrpComp()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_GRP_COMP_OFFSET = 90;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final QuoteEntryGrpCompList quoteEntryGrpCompList = new QuoteEntryGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Entry Grp Comp entries as {@link #noQuoteEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_ENTRY_GRP_COMP_OFFSET + (long) noQuoteEntries() * QuoteEntryGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Sender Location Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long senderLocationId() {
        return Codec.getLongLE(buffer, offset + SENDER_LOCATION_ID_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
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
     * Regulatory Id
     *
     * @return the value
     */
    public long regulatoryId() {
        return Codec.getIntLE(buffer, offset + REGULATORY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Enrichment Rule Id
     *
     * @return the value
     */
    public int enrichmentRuleId() {
        return Codec.getShortLE(buffer, offset + ENRICHMENT_RULE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price Validity Check Type
     *
     * @return the value, or null when the protocol declares none for {@link #priceValidityCheckTypeRaw()}
     */
    public PriceValidityCheckType priceValidityCheckType() {
        return PriceValidityCheckType.get(priceValidityCheckTypeRaw());
    }

    /**
     * Price Validity Check Type
     *
     * @return the value as it was sent
     */
    public short priceValidityCheckTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_VALIDITY_CHECK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quote Size Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteSizeTypeRaw()}
     */
    public QuoteSizeType quoteSizeType() {
        return QuoteSizeType.get(quoteSizeTypeRaw());
    }

    /**
     * Quote Size Type
     *
     * @return the value as it was sent
     */
    public short quoteSizeTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_SIZE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Stpc Flag
     *
     * @return the value, or null when the protocol declares none for {@link #stpcFlagRaw()}
     */
    public StpcFlag stpcFlag() {
        return StpcFlag.get(stpcFlagRaw());
    }

    /**
     * Stpc Flag
     *
     * @return the value as it was sent
     */
    public short stpcFlagRaw() {
        return (short) (buffer.getByte(offset + STPC_FLAG_OFFSET) & 0xFF);
    }

    /**
     * No Quote Entries
     *
     * @return the value
     */
    public short noQuoteEntries() {
        return (short) (buffer.getByte(offset + NO_QUOTE_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * Algo Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoId() {
        return algoIdView.wrap(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Cp Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cpCode() {
        return cpCodeView.wrap(buffer, offset + CP_CODE_OFFSET);
    }

    /**
     * Quote Entry Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noQuoteEntries()} counts
     */
    public QuoteEntryGrpCompList quoteEntryGrpComp() {
        return quoteEntryGrpCompList.wrap(buffer, offset + QUOTE_ENTRY_GRP_COMP_OFFSET, (int) noQuoteEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", regulatoryId=").append(regulatoryId());
        builder.append(", enrichmentRuleId=").append(enrichmentRuleId());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        PriceValidityCheckType priceValidityCheckType = priceValidityCheckType();
        if (priceValidityCheckType == null) {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckTypeRaw());
        }
        else {
            builder.append(", priceValidityCheckType=").append(priceValidityCheckType.name());
        }
        QuoteSizeType quoteSizeType = quoteSizeType();
        if (quoteSizeType == null) {
            builder.append(", quoteSizeType=").append(quoteSizeTypeRaw());
        }
        else {
            builder.append(", quoteSizeType=").append(quoteSizeType.name());
        }
        StpcFlag stpcFlag = stpcFlag();
        if (stpcFlag == null) {
            builder.append(", stpcFlag=").append(stpcFlagRaw());
        }
        else {
            builder.append(", stpcFlag=").append(stpcFlag.name());
        }
        builder.append(", noQuoteEntries=").append(noQuoteEntries());
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        builder.append(", quoteEntryGrpComp=[");
        QuoteEntryGrpCompList entries = quoteEntryGrpComp();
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
