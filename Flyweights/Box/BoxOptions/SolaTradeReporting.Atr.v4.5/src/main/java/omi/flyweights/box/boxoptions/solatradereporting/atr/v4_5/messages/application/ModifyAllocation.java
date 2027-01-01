package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.AccountType;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums.OpenClose;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.TextView;

/**
 * Represents the ModifyAllocation message from the SolaTradeReporting protocol.
 *
 * <p>
 * The guide states this message as having the same structure as message type 42, whose fields are written out here. The guide heads this message 106 bytes, while the fields it states measure 122 including the 28 byte header.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyAllocation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Allocation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 94;

    /**
     * Where {@link #referenceTransactionId()} starts, from the message's start.
     */
    public static final int REFERENCE_TRANSACTION_ID_OFFSET = 0;

    /**
     * Where {@link #referenceTradeNumber()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #giveUpFirm()} starts, from the message's start.
     */
    public static final int GIVE_UP_FIRM_OFFSET = 25;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 29;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 37;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 38;

    /**
     * Where {@link #clientAccountNumber()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_NUMBER_OFFSET = 39;

    /**
     * Where {@link #subTraderId()} starts, from the message's start.
     */
    public static final int SUB_TRADER_ID_OFFSET = 51;

    /**
     * Where {@link #cmtaBroker()} starts, from the message's start.
     */
    public static final int CMTA_BROKER_OFFSET = 54;

    /**
     * Where {@link #clientMemo()} starts, from the message's start.
     */
    public static final int CLIENT_MEMO_OFFSET = 58;

    /**
     * Where {@link #additionalFirm()} starts, from the message's start.
     */
    public static final int ADDITIONAL_FIRM_OFFSET = 74;

    /**
     * Where {@link #additionalClientMemo()} starts, from the message's start.
     */
    public static final int ADDITIONAL_CLIENT_MEMO_OFFSET = 78;

    private final TextView referenceTradeNumberView = new TextView(15, (byte) ' ', false, true);

    private final TextView giveUpFirmView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientAccountNumberView = new TextView(12, (byte) ' ', false, true);

    private final TextView subTraderIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView clientMemoView = new TextView(16, (byte) ' ', false, true);

    private final TextView additionalClientMemoView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyAllocation() {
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
     * For Message Type 42 – New Allocation Identifies the Unique Transaction ID of the parent Trade under which the Allocation is to be created. For Message Type 43 – Modify Allocation Identifies the Unique Transaction ID of the original Allocation which is to be modified. For Message Type 52 – New Give-Up Identifies the Unique Transaction ID of the parent Trade under which the Give-Up is to be created. For Message Type 53 – Modify Give-Up Identifies the Unique Transaction ID of the original Give- Up which is to be modified.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long referenceTransactionId() {
        return Codec.getDigits(buffer, offset + REFERENCE_TRANSACTION_ID_OFFSET, 10);
    }

    /**
     * Identification of the Trade received from the Message Type 30 - Trade This refers to the Trade Number under which a New Allocation (or Give-Up) is to be created or under which an existing Allocation (or Give-Up) is to be modified.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceTradeNumber() {
        return referenceTradeNumberView.wrap(buffer, offset + REFERENCE_TRADE_NUMBER_OFFSET);
    }

    /**
     * Contains the Give-Up Firm Applies only for Message Type 52 (New Give-Up) or Message Type 53 (Modify Give-Up), otherwise leave blank. The guide states no data type for this field; read as alphabetic, as every other firm field of this width is.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveUpFirm() {
        return giveUpFirmView.wrap(buffer, offset + GIVE_UP_FIRM_OFFSET);
    }

    /**
     * Contains the Give-Up Firm Applies only for Message Type 52 (New Give-Up) or Message Type 53 (Modify Give-Up), otherwise leave blank. The guide states no data type for this field; read as alphabetic, as every other firm field of this width is.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveUpFirmRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_UP_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Volume of the trade Right justified, Zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long volume() {
        return Codec.getDigits(buffer, offset + VOLUME_OFFSET, 8);
    }

    /**
     * Account type of the Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker FLEX Symbology: Symbol is prefixed by one of the following: ‘1’ (American FLEX Option, Physical-Settled) ‘2’ (European FLEX Option, Physical-Settled) ‘3’ (American FLEX Option, Cash-Settled) ‘4’ (European FLEX Option, Cash-Settled)
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account type of the Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker FLEX Symbology: Symbol is prefixed by one of the following: ‘1’ (American FLEX Option, Physical-Settled) ‘2’ (European FLEX Option, Physical-Settled) ‘3’ (American FLEX Option, Cash-Settled) ‘4’ (European FLEX Option, Cash-Settled)
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Position of the trade O: Open C: Close
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Position of the trade O: Open C: Close
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Left justified, right blank filled Used with Client Order ID and Client Memo for Order Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccountNumber() {
        return clientAccountNumberView.wrap(buffer, offset + CLIENT_ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * For Allocation (40) and Allocation Cancel (41) messages, the 'Sub-trader ID' field contains the Market Maker OCC sub-account. For Trade (30) and Trade Cancel (31) messages, the ‘Sub-trader ID’ field contains the last 2 digits of the Trader ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subTraderId() {
        return subTraderIdView.wrap(buffer, offset + SUB_TRADER_ID_OFFSET);
    }

    /**
     * For Allocation (40) and Allocation Cancel (41) messages, the 'Sub-trader ID' field contains the Market Maker OCC sub-account. For Trade (30) and Trade Cancel (31) messages, the ‘Sub-trader ID’ field contains the last 2 digits of the Trader ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subTraderIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SUB_TRADER_ID_OFFSET);
    }

    /**
     * Contains the numeric portion of the Firm ID who will receive the trade in a CMTA
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cmtaBroker() {
        return Codec.getDigits(buffer, offset + CMTA_BROKER_OFFSET, 4);
    }

    /**
     * Left justified, right blank filled Used with Client Account Number and Client Order ID for Order Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientMemo() {
        return clientMemoView.wrap(buffer, offset + CLIENT_MEMO_OFFSET);
    }

    /**
     * Contains the numeric portion of the BOX Participant ID (FirmID) to which this message is to be drop-copied In the [0001,9999] range Right justified, zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long additionalFirm() {
        return Codec.getDigits(buffer, offset + ADDITIONAL_FIRM_OFFSET, 4);
    }

    /**
     * Left justified, right blank filled Free text field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView additionalClientMemo() {
        return additionalClientMemoView.wrap(buffer, offset + ADDITIONAL_CLIENT_MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("referenceTransactionId=");
        Codec.appendText(builder, buffer, offset + REFERENCE_TRANSACTION_ID_OFFSET, 10);
        builder.append(", referenceTradeNumber=").append(referenceTradeNumber());
        builder.append(", giveUpFirm=").append(giveUpFirm());
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", clientAccountNumber=").append(clientAccountNumber());
        builder.append(", subTraderId=").append(subTraderId());
        builder.append(", cmtaBroker=");
        Codec.appendText(builder, buffer, offset + CMTA_BROKER_OFFSET, 4);
        builder.append(", clientMemo=").append(clientMemo());
        builder.append(", additionalFirm=");
        Codec.appendText(builder, buffer, offset + ADDITIONAL_FIRM_OFFSET, 4);
        builder.append(", additionalClientMemo=").append(additionalClientMemo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
