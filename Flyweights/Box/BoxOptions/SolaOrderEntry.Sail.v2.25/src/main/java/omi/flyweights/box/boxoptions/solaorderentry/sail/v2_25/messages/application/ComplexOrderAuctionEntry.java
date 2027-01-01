package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.AccountType;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.ClearingOperationMode;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.HedgeSpec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.OpenClose;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.QuantityTerm;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.SpecialPriceTerm;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.VerbSide;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.ComplexOrderAuctionEntryOccurrenceEntry;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.groups.ComplexOrderAuctionEntryOccurrenceList;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.DecodeException;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the ComplexOrderAuctionEntry message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderAuctionEntry extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Auction Entry";

    /**
     * The least length of the message in bytes, with no Complex Order Auction Entry Occurrence entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 366;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #verbSide()} starts, from the message's start.
     */
    public static final int VERB_SIDE_OFFSET = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 7;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 15;

    /**
     * Where {@link #buyingClearingDataClearingInstruction()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET = 25;

    /**
     * Where {@link #buyingClearingDataAccountType()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET = 37;

    /**
     * Where {@link #buyingClearingDataOpenClose()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_OPEN_CLOSE_OFFSET = 38;

    /**
     * Where {@link #buyingClearingDataHedgeSpec()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_HEDGE_SPEC_OFFSET = 39;

    /**
     * Where {@link #buyingClearingDataClearingOperationMode()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_CLEARING_OPERATION_MODE_OFFSET = 40;

    /**
     * Where {@link #buyingClearingDataClearingDestination()} starts, from the message's start.
     */
    public static final int BUYING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET = 41;

    /**
     * Where {@link #sellingClearingDataClearingInstruction()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET = 45;

    /**
     * Where {@link #sellingClearingDataAccountType()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET = 57;

    /**
     * Where {@link #sellingClearingDataOpenClose()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_OPEN_CLOSE_OFFSET = 58;

    /**
     * Where {@link #sellingClearingDataHedgeSpec()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_HEDGE_SPEC_OFFSET = 59;

    /**
     * Where {@link #sellingClearingDataClearingOperationMode()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_CLEARING_OPERATION_MODE_OFFSET = 60;

    /**
     * Where {@link #sellingClearingDataClearingDestination()} starts, from the message's start.
     */
    public static final int SELLING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET = 61;

    /**
     * Where {@link #buyingOwnerDataClientOrderId()} starts, from the message's start.
     */
    public static final int BUYING_OWNER_DATA_CLIENT_ORDER_ID_OFFSET = 65;

    /**
     * Where {@link #buyingOwnerDataPoundSign()} starts, from the message's start.
     */
    public static final int BUYING_OWNER_DATA_POUND_SIGN_OFFSET = 85;

    /**
     * Where {@link #buyingOwnerDataMemo()} starts, from the message's start.
     */
    public static final int BUYING_OWNER_DATA_MEMO_OFFSET = 86;

    /**
     * Where {@link #sellingOwnerDataClientOrderId()} starts, from the message's start.
     */
    public static final int SELLING_OWNER_DATA_CLIENT_ORDER_ID_OFFSET = 136;

    /**
     * Where {@link #sellingOwnerDataPoundSign()} starts, from the message's start.
     */
    public static final int SELLING_OWNER_DATA_POUND_SIGN_OFFSET = 156;

    /**
     * Where {@link #sellingOwnerDataMemo()} starts, from the message's start.
     */
    public static final int SELLING_OWNER_DATA_MEMO_OFFSET = 157;

    /**
     * Where {@link #imlHandling()} starts, from the message's start.
     */
    public static final int IML_HANDLING_OFFSET = 207;

    /**
     * Where {@link #specialPriceTerm()} starts, from the message's start.
     */
    public static final int SPECIAL_PRICE_TERM_OFFSET = 208;

    /**
     * Where {@link #additionalPrice()} starts, from the message's start.
     */
    public static final int ADDITIONAL_PRICE_OFFSET = 209;

    /**
     * Where {@link #quantityTerm()} starts, from the message's start.
     */
    public static final int QUANTITY_TERM_OFFSET = 219;

    /**
     * Where {@link #additionalQuantity()} starts, from the message's start.
     */
    public static final int ADDITIONAL_QUANTITY_OFFSET = 220;

    /**
     * Where {@link #buyingPostTradingInstruction()} starts, from the message's start.
     */
    public static final int BUYING_POST_TRADING_INSTRUCTION_OFFSET = 228;

    /**
     * Where {@link #sellingPostTradingInstruction()} starts, from the message's start.
     */
    public static final int SELLING_POST_TRADING_INSTRUCTION_OFFSET = 278;

    /**
     * Where {@link #buyingAdditionalClientMemo()} starts, from the message's start.
     */
    public static final int BUYING_ADDITIONAL_CLIENT_MEMO_OFFSET = 328;

    /**
     * Where {@link #sellingAdditionalClientMemo()} starts, from the message's start.
     */
    public static final int SELLING_ADDITIONAL_CLIENT_MEMO_OFFSET = 344;

    /**
     * Where {@link #nbLegs()} starts, from the message's start.
     */
    public static final int NB_LEGS_OFFSET = 364;

    /**
     * Where {@link #complexOrderAuctionEntryOccurrence()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_AUCTION_ENTRY_OCCURRENCE_OFFSET = 366;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView priceView = new TextView(10, (byte) '0', true, false);

    private final TextView buyingClearingDataClearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView buyingClearingDataClearingDestinationView = new TextView(4, (byte) '0', true, false);

    private final TextView sellingClearingDataClearingInstructionView = new TextView(12, (byte) '0', true, false);

    private final TextView sellingClearingDataClearingDestinationView = new TextView(4, (byte) '0', true, false);

    private final TextView buyingOwnerDataClientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView buyingOwnerDataMemoView = new TextView(50, (byte) ' ', false, true);

    private final TextView sellingOwnerDataClientOrderIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView sellingOwnerDataMemoView = new TextView(50, (byte) ' ', false, true);

    private final TextView additionalPriceView = new TextView(10, (byte) '0', true, false);

    private final TextView buyingPostTradingInstructionView = new TextView(50, (byte) ' ', false, true);

    private final TextView sellingPostTradingInstructionView = new TextView(50, (byte) ' ', false, true);

    private final TextView buyingAdditionalClientMemoView = new TextView(16, (byte) ' ', false, true);

    private final TextView sellingAdditionalClientMemoView = new TextView(16, (byte) ' ', false, true);

    private final ComplexOrderAuctionEntryOccurrenceList complexOrderAuctionEntryOccurrenceList = new ComplexOrderAuctionEntryOccurrenceList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderAuctionEntry() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Order Auction Entry Occurrence entries as {@link #nbLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     * @throws DecodeException when the count is not digits
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_ORDER_AUCTION_ENTRY_OCCURRENCE_OFFSET + complexOrderAuctionEntryOccurrenceCount() * ComplexOrderAuctionEntryOccurrenceEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    private long complexOrderAuctionEntryOccurrenceCount() {
        long count = nbLegs();
        if (count < 0) {
            throw new DecodeException("Complex Order Auction Entry counts its Complex Order Auction Entry Occurrence entries in characters that are not digits");
        }
        return count;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentOptional() {
        return instrumentOptionalView.wrap(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value, or null when the protocol declares none for {@link #verbSideRaw()}
     */
    public VerbSide verbSide() {
        return VerbSide.get(verbSideRaw());
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the value as it was sent
     */
    public char verbSideRaw() {
        return (char) (buffer.getByte(offset + VERB_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts or shares
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long quantity() {
        return Codec.getDigits(buffer, offset + QUANTITY_OFFSET, 8);
    }

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Client Account Number Following characters are accepted but are not transferred to OCC on trade submissions: &gt; (greater than), &lt; (less than), ‘ (single quote), “ (double quote), &amp; (ampersand)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingClearingDataClearingInstruction() {
        return buyingClearingDataClearingInstructionView.wrap(buffer, offset + BUYING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataAccountTypeRaw()}
     */
    public AccountType buyingClearingDataAccountType() {
        return AccountType.get(buyingClearingDataAccountTypeRaw());
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataAccountTypeRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataOpenCloseRaw()}
     */
    public OpenClose buyingClearingDataOpenClose() {
        return OpenClose.get(buyingClearingDataOpenCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataOpenCloseRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataHedgeSpecRaw()}
     */
    public HedgeSpec buyingClearingDataHedgeSpec() {
        return HedgeSpec.get(buyingClearingDataHedgeSpecRaw());
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataHedgeSpecRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value, or null when the protocol declares none for {@link #buyingClearingDataClearingOperationModeRaw()}
     */
    public ClearingOperationMode buyingClearingDataClearingOperationMode() {
        return ClearingOperationMode.get(buyingClearingDataClearingOperationModeRaw());
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value as it was sent
     */
    public char buyingClearingDataClearingOperationModeRaw() {
        return (char) (buffer.getByte(offset + BUYING_CLEARING_DATA_CLEARING_OPERATION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingClearingDataClearingDestination() {
        return buyingClearingDataClearingDestinationView.wrap(buffer, offset + BUYING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyingClearingDataClearingDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + BUYING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client Account Number Following characters are accepted but are not transferred to OCC on trade submissions: &gt; (greater than), &lt; (less than), ‘ (single quote), “ (double quote), &amp; (ampersand)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingClearingDataClearingInstruction() {
        return sellingClearingDataClearingInstructionView.wrap(buffer, offset + SELLING_CLEARING_DATA_CLEARING_INSTRUCTION_OFFSET);
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataAccountTypeRaw()}
     */
    public AccountType sellingClearingDataAccountType() {
        return AccountType.get(sellingClearingDataAccountTypeRaw());
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataAccountTypeRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataOpenCloseRaw()}
     */
    public OpenClose sellingClearingDataOpenClose() {
        return OpenClose.get(sellingClearingDataOpenCloseRaw());
    }

    /**
     * Indicates how the Participant's position will be handled by the clearing system. Valid Values for options and individual leg of a Complex Order instrument: C: Close (all legs or single instrument) O: Open (all legs or single instrument) For Complex Orders, ' ' must be used. It indicates that the OpenClose positions are specified in the Post Trading Instruction field. For Legacy support, the following values are still supported for Complex Orders: 1: 1st leg Open, 2nd leg Close 2: 1st leg Close, 2nd leg Open 3: 1st leg Open, 2nd leg Open, 3rd leg Close 4: 1st leg Open, 2nd leg Close, 3rd leg Open 5: 1st leg Open, 2nd leg Close, 3rd leg Close 6: 1st leg Close, 2nd leg Open, 3rd leg Open 7: 1st leg Close, 2nd leg Open, 3rd leg Close 8: 1st leg Close, 2nd leg Close, 3rd leg Open A: 1st leg Open, 2nd leg Open, 3rd leg Open, 4th leg Close B: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Open D: 1st leg Open, 2nd leg Open, 3rd leg Close, 4th leg Close E: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Open F: 1st leg Open, 2nd leg Close, 3rd leg Open, 4th leg Close G: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Open H: 1st leg Open, 2nd leg Close, 3rd leg Close, 4th leg Close I: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Open J: 1st leg Close, 2nd leg Open, 3rd leg Open, 4th leg Close K: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Open L: 1st leg Close, 2nd leg Open, 3rd leg Close, 4th leg Close M: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Open N: 1st leg Close, 2nd leg Close, 3rd leg Open, 4th leg Close P: 1st leg Close, 2nd leg Close, 3rd leg Close, 4th leg Open
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataOpenCloseRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataHedgeSpecRaw()}
     */
    public HedgeSpec sellingClearingDataHedgeSpec() {
        return HedgeSpec.get(sellingClearingDataHedgeSpecRaw());
    }

    /**
     * H: Hedger S: Speculator
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataHedgeSpecRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_HEDGE_SPEC_OFFSET) & 0xFF);
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value, or null when the protocol declares none for {@link #sellingClearingDataClearingOperationModeRaw()}
     */
    public ClearingOperationMode sellingClearingDataClearingOperationMode() {
        return ClearingOperationMode.get(sellingClearingDataClearingOperationModeRaw());
    }

    /**
     * Indicates the pre-posting action to be taken by the clearing system when a trade has occurred. When this field is filled, the field 'Clearing Destination' must also be filled. Space: No clearing operation C: CMTA (Clearing Member Trading Agreement), firm will be defined in the Clearing Destination field G: Give-Up Firm will be defined in the Clearing Destination field I: Both CMTA and Give-Up firms will be defined in the Post Trading Instruction field
     *
     * @return the value as it was sent
     */
    public char sellingClearingDataClearingOperationModeRaw() {
        return (char) (buffer.getByte(offset + SELLING_CLEARING_DATA_CLEARING_OPERATION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingClearingDataClearingDestination() {
        return sellingClearingDataClearingDestinationView.wrap(buffer, offset + SELLING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET);
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellingClearingDataClearingDestinationRaw() {
        return (Codec.getIntBE(buffer, offset + SELLING_CLEARING_DATA_CLEARING_DESTINATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingOwnerDataClientOrderId() {
        return buyingOwnerDataClientOrderIdView.wrap(buffer, offset + BUYING_OWNER_DATA_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Printed by the guide as a field named #. Separates the ClientOrderId from the Memo within Owner Data: anything before it is the ClientOrderId, anything after it the Memo. # Pound sign
     *
     * @return the character
     */
    public char buyingOwnerDataPoundSign() {
        return (char) (buffer.getByte(offset + BUYING_OWNER_DATA_POUND_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Free text zone can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingOwnerDataMemo() {
        return buyingOwnerDataMemoView.wrap(buffer, offset + BUYING_OWNER_DATA_MEMO_OFFSET);
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingOwnerDataClientOrderId() {
        return sellingOwnerDataClientOrderIdView.wrap(buffer, offset + SELLING_OWNER_DATA_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Printed by the guide as a field named #. Separates the ClientOrderId from the Memo within Owner Data: anything before it is the ClientOrderId, anything after it the Memo. # Pound sign
     *
     * @return the character
     */
    public char sellingOwnerDataPoundSign() {
        return (char) (buffer.getByte(offset + SELLING_OWNER_DATA_POUND_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Free text zone can be used to transmit additional information for processing. No validations are carried out on this field.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingOwnerDataMemo() {
        return sellingOwnerDataMemoView.wrap(buffer, offset + SELLING_OWNER_DATA_MEMO_OFFSET);
    }

    /**
     * All Public Customer Orders sent to BOX must include NBBO filtering instructions: 1. NBBO Filtering and IML Routing: The order is filtered for NBBO and is routed to the best away Exchange if it is executed and BOX is not at NBBO. 2. No NBBO Filtering: The order is not filtered for NBBO. This type of filtering is not acceptable for Public Customer and Broker Dealer origin orders, regardless of whether they are for BOX Participants or not. 3. NBBO Filtering and No IML Routing: Order filtered against NBBO without Inter-Market Linkage routing instructions, the Order being rejected back to the sender if it is marketable at the time of reception and BOX is not at NBBO. For Complex Order, this is the only valid value. 4. InBound ISO order. The order is a Limit and IOC order. It is not filtered against NBBO and not routed away. 5. Contingent Orders: Specifies that the Auction or Floor Trade is contingent and should not be controlled against the NBBO for the execution price. Only used for Solicitation, Facilitation and Floor Trades. The only values supported for Solicitation and Facilitation are 3 and 5. 6. No Exposure for Complex Order Instrument upon entry. Default behaviour for Complex Order Instrument is to be exposed upon entry. Only valid for Complex Order.
     *
     * @return the character
     */
    public char imlHandling() {
        return (char) (buffer.getByte(offset + IML_HANDLING_OFFSET) & 0xFF);
    }

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     *
     * @return the value, or null when the protocol declares none for {@link #specialPriceTermRaw()}
     */
    public SpecialPriceTerm specialPriceTerm() {
        return SpecialPriceTerm.get(specialPriceTermRaw());
    }

    /**
     * PIP Solicitation Facilitation B: Solicitation Auction C: Facilitation Auction G: Regular PIP X: Customer Cross Order or Qualified Contingent Cross Order Note: These values specify the type of Auction to be started. Order Entry ’ ’: (Blank), No Special Price Term O: Directed Order P: Preferenced Order R: Floor Trade A: Indication of Interest
     *
     * @return the value as it was sent
     */
    public char specialPriceTermRaw() {
        return (char) (buffer.getByte(offset + SPECIAL_PRICE_TERM_OFFSET) & 0xFF);
    }

    /**
     * Must be left empty for Solicitation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView additionalPrice() {
        return additionalPriceView.wrap(buffer, offset + ADDITIONAL_PRICE_OFFSET);
    }

    /**
     * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
     *
     * @return the value, or null when the protocol declares none for {@link #quantityTermRaw()}
     */
    public QuantityTerm quantityTerm() {
        return QuantityTerm.get(quantityTermRaw());
    }

    /**
     * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
     *
     * @return the value as it was sent
     */
    public char quantityTermRaw() {
        return (char) (buffer.getByte(offset + QUANTITY_TERM_OFFSET) & 0xFF);
    }

    /**
     * For OA Auction Entry, indicates the number of contracts the InitO is willing to surrender. For Solicitation, Facilitation and Floor Trade it is used when the field Quantity Term is set to ’B’. It must contain a quantity less than or equal to the quantity being auctioned.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long additionalQuantity() {
        return Codec.getDigits(buffer, offset + ADDITIONAL_QUANTITY_OFFSET, 8);
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingPostTradingInstruction() {
        return buyingPostTradingInstructionView.wrap(buffer, offset + BUYING_POST_TRADING_INSTRUCTION_OFFSET);
    }

    /**
     * String of characters This field is used for 4 reasons: Specify a CMTA Specify a Give-Up Firm Specify a SubAccount at OCC. The SubAccount represents the Market Maker ID (MMID) at OCC. Specify the Open Close of a Complex Order The information can be specified as follows: To specify a CMTA, enclose the CMTA Firm ID (up to 4 digits) between 2 'C' To specify a Give-Up Firm, enclose the Give-Up Firm ID (up to 4 digits) between 2 'G' To specify a SubAccount (ClearingAccount at OCC), enclose the SubAccount between 2 ‘#’ (pound sign). SubAccount is defined as a string up to 3 AlphaNumeric as is currently supported by OCC). Any preceeding space is allowed, but any trailing space is ignored. o #ABC# means ‘ABC’ will be sent to OCC (Sent as is) o # AB# means ‘ AB’ will be sent to OCC (Preceding space conserved) o #AB # means ‘AB’ will be sent to OCC (Trailing space removed) o #ABCD# means ‘ABC’ (truncated to 3) will be sent to OCC To specify the OpenClose of a Complex Order, enclose the Open (O) or Close (C) position of each leg between 2 'P' - up to 16 legs Open/Close are supported. For example: "C950CG980G#ABC#POOCCOCOCCCP" is interpreted as follows: The CMTA is 950 The Give-Up is 980 The SubAccount is ABC The Open/Close of the 10 legs of the strategy is as follows: . Leg 1: Open . Leg 2: Open . Leg 3: Close . Leg 4: Close . Leg 5: Open . Leg 6: Close . Leg 7: Open . Leg 8: Close . Leg 9: Close . Leg 10: Close
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingPostTradingInstruction() {
        return sellingPostTradingInstructionView.wrap(buffer, offset + SELLING_POST_TRADING_INSTRUCTION_OFFSET);
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyingAdditionalClientMemo() {
        return buyingAdditionalClientMemoView.wrap(buffer, offset + BUYING_ADDITIONAL_CLIENT_MEMO_OFFSET);
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellingAdditionalClientMemo() {
        return sellingAdditionalClientMemoView.wrap(buffer, offset + SELLING_ADDITIONAL_CLIENT_MEMO_OFFSET);
    }

    /**
     * Stated inline as Numeric (2)
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long nbLegs() {
        return Codec.getDigits(buffer, offset + NB_LEGS_OFFSET, 2);
    }

    /**
     * The guide states this block as 2 to 16 occurrences.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #nbLegs()} counts
     */
    public ComplexOrderAuctionEntryOccurrenceList complexOrderAuctionEntryOccurrence() {
        return complexOrderAuctionEntryOccurrenceList.wrap(buffer, offset + COMPLEX_ORDER_AUCTION_ENTRY_OCCURRENCE_OFFSET, (int) complexOrderAuctionEntryOccurrenceCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
        VerbSide verbSide = verbSide();
        if (verbSide == null) {
            builder.append(", verbSide=").append(verbSideRaw());
        }
        else {
            builder.append(", verbSide=").append(verbSide.name());
        }
        builder.append(", quantity=");
        Codec.appendText(builder, buffer, offset + QUANTITY_OFFSET, 8);
        builder.append(", price=").append(price());
        builder.append(", buyingClearingDataClearingInstruction=").append(buyingClearingDataClearingInstruction());
        AccountType buyingClearingDataAccountType = buyingClearingDataAccountType();
        if (buyingClearingDataAccountType == null) {
            builder.append(", buyingClearingDataAccountType=").append(buyingClearingDataAccountTypeRaw());
        }
        else {
            builder.append(", buyingClearingDataAccountType=").append(buyingClearingDataAccountType.name());
        }
        OpenClose buyingClearingDataOpenClose = buyingClearingDataOpenClose();
        if (buyingClearingDataOpenClose == null) {
            builder.append(", buyingClearingDataOpenClose=").append(buyingClearingDataOpenCloseRaw());
        }
        else {
            builder.append(", buyingClearingDataOpenClose=").append(buyingClearingDataOpenClose.name());
        }
        HedgeSpec buyingClearingDataHedgeSpec = buyingClearingDataHedgeSpec();
        if (buyingClearingDataHedgeSpec == null) {
            builder.append(", buyingClearingDataHedgeSpec=").append(buyingClearingDataHedgeSpecRaw());
        }
        else {
            builder.append(", buyingClearingDataHedgeSpec=").append(buyingClearingDataHedgeSpec.name());
        }
        ClearingOperationMode buyingClearingDataClearingOperationMode = buyingClearingDataClearingOperationMode();
        if (buyingClearingDataClearingOperationMode == null) {
            builder.append(", buyingClearingDataClearingOperationMode=").append(buyingClearingDataClearingOperationModeRaw());
        }
        else {
            builder.append(", buyingClearingDataClearingOperationMode=").append(buyingClearingDataClearingOperationMode.name());
        }
        builder.append(", buyingClearingDataClearingDestination=").append(buyingClearingDataClearingDestination());
        builder.append(", sellingClearingDataClearingInstruction=").append(sellingClearingDataClearingInstruction());
        AccountType sellingClearingDataAccountType = sellingClearingDataAccountType();
        if (sellingClearingDataAccountType == null) {
            builder.append(", sellingClearingDataAccountType=").append(sellingClearingDataAccountTypeRaw());
        }
        else {
            builder.append(", sellingClearingDataAccountType=").append(sellingClearingDataAccountType.name());
        }
        OpenClose sellingClearingDataOpenClose = sellingClearingDataOpenClose();
        if (sellingClearingDataOpenClose == null) {
            builder.append(", sellingClearingDataOpenClose=").append(sellingClearingDataOpenCloseRaw());
        }
        else {
            builder.append(", sellingClearingDataOpenClose=").append(sellingClearingDataOpenClose.name());
        }
        HedgeSpec sellingClearingDataHedgeSpec = sellingClearingDataHedgeSpec();
        if (sellingClearingDataHedgeSpec == null) {
            builder.append(", sellingClearingDataHedgeSpec=").append(sellingClearingDataHedgeSpecRaw());
        }
        else {
            builder.append(", sellingClearingDataHedgeSpec=").append(sellingClearingDataHedgeSpec.name());
        }
        ClearingOperationMode sellingClearingDataClearingOperationMode = sellingClearingDataClearingOperationMode();
        if (sellingClearingDataClearingOperationMode == null) {
            builder.append(", sellingClearingDataClearingOperationMode=").append(sellingClearingDataClearingOperationModeRaw());
        }
        else {
            builder.append(", sellingClearingDataClearingOperationMode=").append(sellingClearingDataClearingOperationMode.name());
        }
        builder.append(", sellingClearingDataClearingDestination=").append(sellingClearingDataClearingDestination());
        builder.append(", buyingOwnerDataClientOrderId=").append(buyingOwnerDataClientOrderId());
        builder.append(", buyingOwnerDataPoundSign=").append(buyingOwnerDataPoundSign());
        builder.append(", buyingOwnerDataMemo=").append(buyingOwnerDataMemo());
        builder.append(", sellingOwnerDataClientOrderId=").append(sellingOwnerDataClientOrderId());
        builder.append(", sellingOwnerDataPoundSign=").append(sellingOwnerDataPoundSign());
        builder.append(", sellingOwnerDataMemo=").append(sellingOwnerDataMemo());
        builder.append(", imlHandling=").append(imlHandling());
        SpecialPriceTerm specialPriceTerm = specialPriceTerm();
        if (specialPriceTerm == null) {
            builder.append(", specialPriceTerm=").append(specialPriceTermRaw());
        }
        else {
            builder.append(", specialPriceTerm=").append(specialPriceTerm.name());
        }
        builder.append(", additionalPrice=").append(additionalPrice());
        QuantityTerm quantityTerm = quantityTerm();
        if (quantityTerm == null) {
            builder.append(", quantityTerm=").append(quantityTermRaw());
        }
        else {
            builder.append(", quantityTerm=").append(quantityTerm.name());
        }
        builder.append(", additionalQuantity=");
        Codec.appendText(builder, buffer, offset + ADDITIONAL_QUANTITY_OFFSET, 8);
        builder.append(", buyingPostTradingInstruction=").append(buyingPostTradingInstruction());
        builder.append(", sellingPostTradingInstruction=").append(sellingPostTradingInstruction());
        builder.append(", buyingAdditionalClientMemo=").append(buyingAdditionalClientMemo());
        builder.append(", sellingAdditionalClientMemo=").append(sellingAdditionalClientMemo());
        builder.append(", nbLegs=");
        Codec.appendText(builder, buffer, offset + NB_LEGS_OFFSET, 2);
        builder.append(", complexOrderAuctionEntryOccurrence=[");
        ComplexOrderAuctionEntryOccurrenceList entries = complexOrderAuctionEntryOccurrence();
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
