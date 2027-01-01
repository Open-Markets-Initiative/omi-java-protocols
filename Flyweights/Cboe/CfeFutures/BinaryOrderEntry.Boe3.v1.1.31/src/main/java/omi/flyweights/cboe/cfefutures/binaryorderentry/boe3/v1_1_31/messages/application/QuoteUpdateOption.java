package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.enums.SizeModifier;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.groups.QuoteUpdateOptionGroupEntry;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.groups.QuoteUpdateOptionGroupList;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the QuoteUpdateOption message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to enter or update one or more option quotes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateOption extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Option";

    /**
     * The least length of the message in bytes, with no Quote Update Option Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 69;

    /**
     * Where {@link #quoteUpdateId()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 16;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 20;

    /**
     * Where {@link #cmtaNumber()} starts, from the message's start.
     */
    public static final int CMTA_NUMBER_OFFSET = 24;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 28;

    /**
     * Where {@link #customGroupId()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OFFSET = 44;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 46;

    /**
     * Where {@link #ctiCode()} starts, from the message's start.
     */
    public static final int CTI_CODE_OFFSET = 47;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 48;

    /**
     * Where {@link #oeoId()} starts, from the message's start.
     */
    public static final int OEO_ID_OFFSET = 49;

    /**
     * Where {@link #sizeModifier()} starts, from the message's start.
     */
    public static final int SIZE_MODIFIER_OFFSET = 67;

    /**
     * Where {@link #quoteCnt()} starts, from the message's start.
     */
    public static final int QUOTE_CNT_OFFSET = 68;

    /**
     * Where {@link #quoteUpdateOptionGroup()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_OPTION_GROUP_OFFSET = 69;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView oeoIdView = new TextView(18, (byte) '\u0000', false, true);

    private final QuoteUpdateOptionGroupList quoteUpdateOptionGroupList = new QuoteUpdateOptionGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateOption() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Update Option Group entries as {@link #quoteCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_UPDATE_OPTION_GROUP_OFFSET + (long) quoteCnt() * QuoteUpdateOptionGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Id chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Supplemental identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Supplemental identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CMTA Number of the firm that will clear the trade
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique account identifier associated with an order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Used to group orders for use in mass cancels where multiple orders can be cancelled by specifying a list of CustomGroupIds
     *
     * @return the value
     */
    public int customGroupId() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * CTI code
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * CTI code
     *
     * @return the value as it was sent
     */
    public char ctiCodeRaw() {
        return (char) (buffer.getByte(offset + CTI_CODE_OFFSET) & 0xFF);
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Y=Manual order entry N =Automated order entry
     *
     * @return the value as it was sent
     */
    public char manualOrderIndicatorRaw() {
        return (char) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Order Entry Operator responsible for this message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oeoId() {
        return oeoIdView.wrap(buffer, offset + OEO_ID_OFFSET);
    }

    /**
     * Controls the behavior of the quote OrderQty field
     *
     * @return the value, or null when the protocol declares none for {@link #sizeModifierRaw()}
     */
    public SizeModifier sizeModifier() {
        return SizeModifier.get(sizeModifierRaw());
    }

    /**
     * Controls the behavior of the quote OrderQty field
     *
     * @return the value as it was sent
     */
    public char sizeModifierRaw() {
        return (char) (buffer.getByte(offset + SIZE_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating groups included in this message
     *
     * @return the value
     */
    public short quoteCnt() {
        return (short) (buffer.getByte(offset + QUOTE_CNT_OFFSET) & 0xFF);
    }

    /**
     * Quote Update Option Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCnt()} counts
     */
    public QuoteUpdateOptionGroupList quoteUpdateOptionGroup() {
        return quoteUpdateOptionGroupList.wrap(buffer, offset + QUOTE_UPDATE_OPTION_GROUP_OFFSET, (int) quoteCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteUpdateId=").append(quoteUpdateId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", cmtaNumber=").append(cmtaNumber());
        builder.append(", account=").append(account());
        builder.append(", customGroupId=").append(customGroupId());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        CtiCode ctiCode = ctiCode();
        if (ctiCode == null) {
            builder.append(", ctiCode=").append(ctiCodeRaw());
        }
        else {
            builder.append(", ctiCode=").append(ctiCode.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", oeoId=").append(oeoId());
        SizeModifier sizeModifier = sizeModifier();
        if (sizeModifier == null) {
            builder.append(", sizeModifier=").append(sizeModifierRaw());
        }
        else {
            builder.append(", sizeModifier=").append(sizeModifier.name());
        }
        builder.append(", quoteCnt=").append(quoteCnt());
        builder.append(", quoteUpdateOptionGroup=[");
        QuoteUpdateOptionGroupList entries = quoteUpdateOptionGroup();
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
