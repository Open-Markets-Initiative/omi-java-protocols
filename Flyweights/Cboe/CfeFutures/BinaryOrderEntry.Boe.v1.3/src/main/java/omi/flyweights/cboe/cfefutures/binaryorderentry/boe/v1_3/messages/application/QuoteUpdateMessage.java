package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.messages.application;

import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.Capacity;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.CtiCode;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.ManualOrderIndicator;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums.SizeModifier;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.groups.QuoteGroupEntry;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.groups.QuoteGroupList;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Codec;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Flyweight;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.Message;
import omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.types.TextView;

/**
 * Represents the QuoteUpdateMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to enter or update one or more quotes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Message";

    /**
     * The least length of the message in bytes, with no Quote Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 75;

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
     * Where {@link #oeoid()} starts, from the message's start.
     */
    public static final int OEOID_OFFSET = 49;

    /**
     * Where {@link #sizeModifier()} starts, from the message's start.
     */
    public static final int SIZE_MODIFIER_OFFSET = 67;

    /**
     * Where {@link #numberOfQuotes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_QUOTES_OFFSET = 74;

    /**
     * Where {@link #quoteGroup()} starts, from the message's start.
     */
    public static final int QUOTE_GROUP_OFFSET = 75;

    private final TextView quoteUpdateIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView oeoidView = new TextView(18, (byte) '\u0000', false, true);

    private final QuoteGroupList quoteGroupList = new QuoteGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Group entries as {@link #numberOfQuotes()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_GROUP_OFFSET + (long) numberOfQuotes() * QuoteGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ID chosen by the client. Characters in the ASCII range 33-126 are allowed, except for comma, semicolon, and pipe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteUpdateId() {
        return quoteUpdateIdView.wrap(buffer, offset + QUOTE_UPDATE_ID_OFFSET);
    }

    /**
     * Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing Firm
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
     * Clearing Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * Clearing Account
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
     * Cmta Number
     *
     * @return the value
     */
    public long cmtaNumber() {
        return Codec.getIntLE(buffer, offset + CMTA_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Custom Group Id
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
     * Cti Code
     *
     * @return the value, or null when the protocol declares none for {@link #ctiCodeRaw()}
     */
    public CtiCode ctiCode() {
        return CtiCode.get(ctiCodeRaw());
    }

    /**
     * Cti Code
     *
     * @return the value as it was sent
     */
    public char ctiCodeRaw() {
        return (char) (buffer.getByte(offset + CTI_CODE_OFFSET) & 0xFF);
    }

    /**
     * Manual Order Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Manual Order Indicator
     *
     * @return the value as it was sent
     */
    public char manualOrderIndicatorRaw() {
        return (char) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Oeoid
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oeoid() {
        return oeoidView.wrap(buffer, offset + OEOID_OFFSET);
    }

    /**
     * Controls the behavior of the OrderQty field. Using “R” allows for a TPH to ensure that in-flight fills or cancels do not result in unwanted additional size exposure.
     *
     * @return the value, or null when the protocol declares none for {@link #sizeModifierRaw()}
     */
    public SizeModifier sizeModifier() {
        return SizeModifier.get(sizeModifierRaw());
    }

    /**
     * Controls the behavior of the OrderQty field. Using “R” allows for a TPH to ensure that in-flight fills or cancels do not result in unwanted additional size exposure.
     *
     * @return the value as it was sent
     */
    public char sizeModifierRaw() {
        return (char) (buffer.getByte(offset + SIZE_MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Number of repeating groups included in this quote update. Allowed values are 1-20.
     *
     * @return the value
     */
    public short numberOfQuotes() {
        return (short) (buffer.getByte(offset + NUMBER_OF_QUOTES_OFFSET) & 0xFF);
    }

    /**
     * Quote Repeating Group
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfQuotes()} counts
     */
    public QuoteGroupList quoteGroup() {
        return quoteGroupList.wrap(buffer, offset + QUOTE_GROUP_OFFSET, (int) numberOfQuotes());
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
        builder.append(", oeoid=").append(oeoid());
        SizeModifier sizeModifier = sizeModifier();
        if (sizeModifier == null) {
            builder.append(", sizeModifier=").append(sizeModifierRaw());
        }
        else {
            builder.append(", sizeModifier=").append(sizeModifier.name());
        }
        builder.append(", numberOfQuotes=").append(numberOfQuotes());
        builder.append(", quoteGroup=[");
        QuoteGroupList entries = quoteGroup();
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
