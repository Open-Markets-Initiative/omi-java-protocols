package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.BookType;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.BuySellIndicator;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.ModifiedCancelledBy;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.OpenClose;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.ProClientIndicator;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.enums.ReasonCode;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Codec;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Flyweight;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.TextView;

/**
 * Represents the OrderCancelConfirmationMessage message from the DropCopy protocol.
 *
 * <p>
 * Confirms an order cancellation, unsolicited when NSE IFSC Control cancels the order, and also sent for the partial cancellation of an IOC order; Last Modified is the cancellation time, the same as Log Time
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelConfirmationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Confirmation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 276;

    /**
     * Where {@link #participantType()} starts, from the message's start.
     */
    public static final int PARTICIPANT_TYPE_OFFSET = 0;

    /**
     * Where {@link #competitorPeriod()} starts, from the message's start.
     */
    public static final int COMPETITOR_PERIOD_OFFSET = 2;

    /**
     * Where {@link #solicitorPeriod()} starts, from the message's start.
     */
    public static final int SOLICITOR_PERIOD_OFFSET = 4;

    /**
     * Where {@link #modifiedCancelledBy()} starts, from the message's start.
     */
    public static final int MODIFIED_CANCELLED_BY_OFFSET = 6;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 8;

    /**
     * Where {@link #tokenNo()} starts, from the message's start.
     */
    public static final int TOKEN_NO_OFFSET = 14;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 18;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 24;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 34;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 38;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 42;

    /**
     * Where {@link #caLevel()} starts, from the message's start.
     */
    public static final int CA_LEVEL_OFFSET = 44;

    /**
     * Where {@link #counterPartyBrokerId()} starts, from the message's start.
     */
    public static final int COUNTER_PARTY_BROKER_ID_OFFSET = 46;

    /**
     * Where {@link #closeoutFlag()} starts, from the message's start.
     */
    public static final int CLOSEOUT_FLAG_OFFSET = 54;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 56;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 58;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 66;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 76;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 78;

    /**
     * Where {@link #disclosedVolume()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOLUME_OFFSET = 80;

    /**
     * Where {@link #disclosedVolumeRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOLUME_REMAINING_OFFSET = 84;

    /**
     * Where {@link #totalVolumeRemaining()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_REMAINING_OFFSET = 88;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 92;

    /**
     * Where {@link #volumeFilledToday()} starts, from the message's start.
     */
    public static final int VOLUME_FILLED_TODAY_OFFSET = 96;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 100;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 104;

    /**
     * Where {@link #goodTillDate()} starts, from the message's start.
     */
    public static final int GOOD_TILL_DATE_OFFSET = 108;

    /**
     * Where {@link #entryDateTime()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_TIME_OFFSET = 112;

    /**
     * Where {@link #minimumFillAonVolume()} starts, from the message's start.
     */
    public static final int MINIMUM_FILL_AON_VOLUME_OFFSET = 116;

    /**
     * Where {@link #lastModified()} starts, from the message's start.
     */
    public static final int LAST_MODIFIED_OFFSET = 120;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 124;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 126;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 128;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 132;

    /**
     * Where {@link #cOrdFiller()} starts, from the message's start.
     */
    public static final int C_ORD_FILLER_OFFSET = 137;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 161;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 162;

    /**
     * Where {@link #proClientIndicator()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_INDICATOR_OFFSET = 174;

    /**
     * Where {@link #settlementPeriod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OFFSET = 176;

    /**
     * Where {@link #additionalOrderFlags()} starts, from the message's start.
     */
    public static final int ADDITIONAL_ORDER_FLAGS_OFFSET = 178;

    /**
     * Where {@link #giveupFlag()} starts, from the message's start.
     */
    public static final int GIVEUP_FLAG_OFFSET = 179;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 180;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 184;

    /**
     * Where {@link #mktReplay()} starts, from the message's start.
     */
    public static final int MKT_REPLAY_OFFSET = 192;

    /**
     * Where {@link #echoBack()} starts, from the message's start.
     */
    public static final int ECHO_BACK_OFFSET = 200;

    /**
     * Where {@link #lastActivityReference()} starts, from the message's start.
     */
    public static final int LAST_ACTIVITY_REFERENCE_OFFSET = 216;

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView counterPartyBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView cOrdFillerView = new TextView(24, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    private final TextView referenceView = new TextView(4, (byte) ' ', false, true);

    private final TextView echoBackView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelConfirmationMessage() {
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
     * Not applicable for regular lot orders
     *
     * @return the character
     */
    public char participantType() {
        return (char) (buffer.getByte(offset + PARTICIPANT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Always zero
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Always zero
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * Who modified or cancelled the order
     *
     * @return the value, or null when the protocol declares none for {@link #modifiedCancelledByRaw()}
     */
    public ModifiedCancelledBy modifiedCancelledBy() {
        return ModifiedCancelledBy.get(modifiedCancelledByRaw());
    }

    /**
     * Who modified or cancelled the order
     *
     * @return the value as it was sent
     */
    public char modifiedCancelledByRaw() {
        return (char) (buffer.getByte(offset + MODIFIED_CANCELLED_BY_OFFSET) & 0xFF);
    }

    /**
     * Reason code for the give up packet
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Reason code for the give up packet
     *
     * @return the value as it was sent
     */
    public short reasonCodeRaw() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * Token number of the contract, or -1 when only the contract descriptor is validated
     *
     * @return the value
     */
    public int tokenNo() {
        return Codec.getIntBE(buffer, offset + TOKEN_NO_OFFSET);
    }

    /**
     * Instrument name of the contract
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Instrument name of the contract
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Contract name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Expiry date of the contract
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getIntBE(buffer, offset + EXPIRY_DATE_OFFSET);
    }

    /**
     * Valid strike for an options contract, and -1 for a futures contract
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option type identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Option type identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Corporate action level, which should be zero
     *
     * @return the value
     */
    public short caLevel() {
        return Codec.getShortBE(buffer, offset + CA_LEVEL_OFFSET);
    }

    /**
     * Counter party broker code for a negotiated trade order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterPartyBrokerId() {
        return counterPartyBrokerIdView.wrap(buffer, offset + COUNTER_PARTY_BROKER_ID_OFFSET);
    }

    /**
     * Counter party broker code for a negotiated trade order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterPartyBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + COUNTER_PARTY_BROKER_ID_OFFSET);
    }

    /**
     * Set to blank
     *
     * @return the character
     */
    public char closeoutFlag() {
        return (char) (buffer.getByte(offset + CLOSEOUT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Set to blank
     *
     * @return the value
     */
    public short orderType() {
        return Codec.getShortBE(buffer, offset + ORDER_TYPE_OFFSET);
    }

    /**
     * Order number of the approved individual order
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the approved individual order
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Trader account number when the order is entered on behalf of a trader, blank for a broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book the order belongs to
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short buySellIndicatorRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_INDICATOR_OFFSET);
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVolume() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOLUME_OFFSET);
    }

    /**
     * Disclosed volume remaining from the original disclosed volume after trades
     *
     * @return the value
     */
    public int disclosedVolumeRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOLUME_REMAINING_OFFSET);
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int totalVolumeRemaining() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOLUME_REMAINING_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Total quantity traded in the day
     *
     * @return the value
     */
    public int volumeFilledToday() {
        return Codec.getIntBE(buffer, offset + VOLUME_FILLED_TODAY_OFFSET);
    }

    /**
     * Order price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Trigger price, applicable only for a stop loss order
     *
     * @return the value
     */
    public int triggerPrice() {
        return Codec.getIntBE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * Date until which the GTD order is retained in the system
     *
     * @return the value
     */
    public int goodTillDate() {
        return Codec.getIntBE(buffer, offset + GOOD_TILL_DATE_OFFSET);
    }

    /**
     * Date and time the order entered the system
     *
     * @return the value
     */
    public int entryDateTime() {
        return Codec.getIntBE(buffer, offset + ENTRY_DATE_TIME_OFFSET);
    }

    /**
     * Minimum fill quantity when the minimum fill attribute is set for the order
     *
     * @return the value
     */
    public int minimumFillAonVolume() {
        return Codec.getIntBE(buffer, offset + MINIMUM_FILL_AON_VOLUME_OFFSET);
    }

    /**
     * Entry date time on an order entry, then the time the order was last modified, in seconds from midnight 1 January 1980
     *
     * @return the value
     */
    public int lastModified() {
        return Codec.getIntBE(buffer, offset + LAST_MODIFIED_OFFSET);
    }

    /**
     * Attributes of the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order entered in the preopen session, or a preopen order modification response; zero for orders entered in other sessions
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * Order entered or modified in the preclose session; zero for orders entered in other sessions
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreclose() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * The order is an NLT order
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsNltIndc() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * The order has gone for a freeze
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * The order has to be modified
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * The order has traded partially or fully
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * A negotiated trade order has found a matching order
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Minimum fill
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * All or none
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Immediate or cancel
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Good till cancel
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order, the default attribute
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Market if touched
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMit() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Stop loss
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsSl() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMarket() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Market order in preopen
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Branch number the broker belongs to
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * User Id of the user
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Trading member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * cOrdFiller
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cOrdFiller() {
        return cOrdFillerView.wrap(buffer, offset + C_ORD_FILLER_OFFSET);
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Whether the trade opens or closes a position
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Id of the participant responsible for settling the trades through the custodians
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
    }

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     *
     * @return the value, or null when the protocol declares none for {@link #proClientIndicatorRaw()}
     */
    public ProClientIndicator proClientIndicator() {
        return ProClientIndicator.get(proClientIndicatorRaw());
    }

    /**
     * Whether the order is entered on behalf of a client or is the broker's own
     *
     * @return the value as it was sent
     */
    public short proClientIndicatorRaw() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_INDICATOR_OFFSET);
    }

    /**
     * Number of days in a settlement cycle, currently 10
     *
     * @return the value
     */
    public short settlementPeriod() {
        return Codec.getShortBE(buffer, offset + SETTLEMENT_PERIOD_OFFSET);
    }

    /**
     * Further attributes of the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte additionalOrderFlags() {
        return buffer.getByte(offset + ADDITIONAL_ORDER_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bit 0 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved1() {
        return (additionalOrderFlags() & 1L) != 0L;
    }

    /**
     * Cancel on logoff
     *
     * @return bit 1 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsCol() {
        return ((additionalOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved3() {
        return ((additionalOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 3 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsAdditionalOrderFlagsReserved4() {
        return ((additionalOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Self trade prevention: zero cancels the order resulting in a self trade as per the exchange's default action, one cancels the active order resulting in the self trade
     *
     * @return bit 4 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsStpc() {
        return ((additionalOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Zero for a session 1 trade, one for a session 2 trade
     *
     * @return bit 5 of {@link #additionalOrderFlags()}
     */
    public boolean additionalOrderFlagsSessionInd() {
        return ((additionalOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 6 through 7 of {@link #additionalOrderFlags()}
     */
    public int additionalOrderFlagsAdditionalOrderFlagsReserved78() {
        return (int) ((additionalOrderFlags() >>> 6) & 0x3L);
    }

    /**
     * Give up flag, A when the give up is approved
     *
     * @return the character
     */
    public char giveupFlag() {
        return (char) (buffer.getByte(offset + GIVEUP_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Reference
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reference() {
        return referenceView.wrap(buffer, offset + REFERENCE_OFFSET);
    }

    /**
     * Reference
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceRaw() {
        return (Codec.getIntBE(buffer, offset + REFERENCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Fifteen digit unique identifier
     *
     * @return the whole number the double carries, or -1 when {@link #nnfFieldRaw()} is no whole number from 0 to 2^53
     */
    public long nnfField() {
        double carried = nnfFieldRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Fifteen digit unique identifier
     *
     * @return the double as it was sent
     */
    public double nnfFieldRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + NNF_FIELD_OFFSET));
    }

    /**
     * Set to zero
     *
     * @return the whole number the double carries, or -1 when {@link #mktReplayRaw()} is no whole number from 0 to 2^53
     */
    public long mktReplay() {
        double carried = mktReplayRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Set to zero
     *
     * @return the double as it was sent
     */
    public double mktReplayRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + MKT_REPLAY_OFFSET));
    }

    /**
     * Sixteen character echo back field for members, which should carry the Algo Id issued by the exchange; blank for a non algo order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView echoBack() {
        return echoBackView.wrap(buffer, offset + ECHO_BACK_OFFSET);
    }

    /**
     * Unique value for the activity, currently in nanoseconds
     *
     * @return the value
     */
    public long lastActivityReference() {
        return Codec.getLongBE(buffer, offset + LAST_ACTIVITY_REFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("participantType=").append(participantType());
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        ModifiedCancelledBy modifiedCancelledBy = modifiedCancelledBy();
        if (modifiedCancelledBy == null) {
            builder.append(", modifiedCancelledBy=").append(modifiedCancelledByRaw());
        }
        else {
            builder.append(", modifiedCancelledBy=").append(modifiedCancelledBy.name());
        }
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        builder.append(", tokenNo=").append(tokenNo());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", symbol=").append(symbol());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", optionType=").append(optionType());
        builder.append(", caLevel=").append(caLevel());
        builder.append(", counterPartyBrokerId=").append(counterPartyBrokerId());
        builder.append(", closeoutFlag=").append(closeoutFlag());
        builder.append(", orderType=").append(orderType());
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        builder.append(", accountNumber=").append(accountNumber());
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", disclosedVolume=").append(disclosedVolume());
        builder.append(", disclosedVolumeRemaining=").append(disclosedVolumeRemaining());
        builder.append(", totalVolumeRemaining=").append(totalVolumeRemaining());
        builder.append(", volume=").append(volume());
        builder.append(", volumeFilledToday=").append(volumeFilledToday());
        builder.append(", price=").append(price());
        builder.append(", triggerPrice=").append(triggerPrice());
        builder.append(", goodTillDate=").append(goodTillDate());
        builder.append(", entryDateTime=").append(entryDateTime());
        builder.append(", minimumFillAonVolume=").append(minimumFillAonVolume());
        builder.append(", lastModified=").append(lastModified());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", branchId=").append(branchId());
        builder.append(", traderId=").append(traderId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", cOrdFiller=").append(cOrdFiller());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", settlor=").append(settlor());
        ProClientIndicator proClientIndicator = proClientIndicator();
        if (proClientIndicator == null) {
            builder.append(", proClientIndicator=").append(proClientIndicatorRaw());
        }
        else {
            builder.append(", proClientIndicator=").append(proClientIndicator.name());
        }
        builder.append(", settlementPeriod=").append(settlementPeriod());
        builder.append(", additionalOrderFlags=").append(additionalOrderFlags());
        builder.append(", giveupFlag=").append(giveupFlag());
        builder.append(", reference=").append(reference());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        long mktReplay = mktReplay();
        if (mktReplay < 0) {
            builder.append(", mktReplay=").append(mktReplayRaw());
        }
        else {
            builder.append(", mktReplay=").append(mktReplay);
        }
        builder.append(", echoBack=").append(echoBack());
        builder.append(", lastActivityReference=").append(lastActivityReference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
