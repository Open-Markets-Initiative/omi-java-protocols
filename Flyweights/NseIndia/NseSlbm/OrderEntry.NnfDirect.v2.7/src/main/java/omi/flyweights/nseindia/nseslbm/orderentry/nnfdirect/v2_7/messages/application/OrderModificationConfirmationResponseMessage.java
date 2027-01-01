package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.BookType;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.BuySell;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.ModCxlBy;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.ParticipantType;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.ProClient;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.ReasonCode;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.TextView;

/**
 * Represents the OrderModificationConfirmationResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as ORDER_MOD_CONFIRMATION when a modification is confirmed, or its freeze is approved
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModificationConfirmationResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modification Confirmation Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 174;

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
     * Where {@link #modCxlBy()} starts, from the message's start.
     */
    public static final int MOD_CXL_BY_OFFSET = 6;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 14;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 24;

    /**
     * Where {@link #auctionNumber()} starts, from the message's start.
     */
    public static final int AUCTION_NUMBER_OFFSET = 26;

    /**
     * Where {@link #opBrokerId()} starts, from the message's start.
     */
    public static final int OP_BROKER_ID_OFFSET = 28;

    /**
     * Where {@link #suspended()} starts, from the message's start.
     */
    public static final int SUSPENDED_OFFSET = 33;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 34;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 42;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 52;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 54;

    /**
     * Where {@link #disclosedVol()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_OFFSET = 56;

    /**
     * Where {@link #disclosedVolRemaining()} starts, from the message's start.
     */
    public static final int DISCLOSED_VOL_REMAINING_OFFSET = 60;

    /**
     * Where {@link #totalVolRemaining()} starts, from the message's start.
     */
    public static final int TOTAL_VOL_REMAINING_OFFSET = 64;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 68;

    /**
     * Where {@link #volumeFilledToday()} starts, from the message's start.
     */
    public static final int VOLUME_FILLED_TODAY_OFFSET = 72;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 76;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #triggerPrice()} starts, from the message's start.
     */
    public static final int TRIGGER_PRICE_OFFSET = 80;

    /**
     * The decimal places of {@link #triggerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #reverseLegSettlDate()} starts, from the message's start.
     */
    public static final int REVERSE_LEG_SETTL_DATE_OFFSET = 84;

    /**
     * Where {@link #entryDateTime()} starts, from the message's start.
     */
    public static final int ENTRY_DATE_TIME_OFFSET = 88;

    /**
     * Where {@link #minFillAon()} starts, from the message's start.
     */
    public static final int MIN_FILL_AON_OFFSET = 92;

    /**
     * Where {@link #lastModified()} starts, from the message's start.
     */
    public static final int LAST_MODIFIED_OFFSET = 96;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 100;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 102;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 104;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 108;

    /**
     * Where {@link #oeRemarks()} starts, from the message's start.
     */
    public static final int OE_REMARKS_OFFSET = 113;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 134;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 138;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 150;

    /**
     * Where {@link #settlementPeriod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OFFSET = 152;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 154;

    /**
     * Where {@link #execTimeStamp()} starts, from the message's start.
     */
    public static final int EXEC_TIME_STAMP_OFFSET = 162;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 172;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView opBrokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView oeRemarksView = new TextView(21, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    private final TextView orderTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModificationConfirmationResponseMessage() {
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
     * C for a competitor order and S for a solicitor order
     *
     * @return the value, or null when the protocol declares none for {@link #participantTypeRaw()}
     */
    public ParticipantType participantType() {
        return ParticipantType.get(participantTypeRaw());
    }

    /**
     * C for a competitor order and S for a solicitor order
     *
     * @return the value as it was sent
     */
    public char participantTypeRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Default competitor period for auction
     *
     * @return the value
     */
    public short competitorPeriod() {
        return Codec.getShortBE(buffer, offset + COMPETITOR_PERIOD_OFFSET);
    }

    /**
     * Default solicitor period for auction
     *
     * @return the value
     */
    public short solicitorPeriod() {
        return Codec.getShortBE(buffer, offset + SOLICITOR_PERIOD_OFFSET);
    }

    /**
     * Which person modified or cancelled the order
     *
     * @return the value, or null when the protocol declares none for {@link #modCxlByRaw()}
     */
    public ModCxlBy modCxlBy() {
        return ModCxlBy.get(modCxlByRaw());
    }

    /**
     * Which person modified or cancelled the order
     *
     * @return the value as it was sent
     */
    public char modCxlByRaw() {
        return (char) (buffer.getByte(offset + MOD_CXL_BY_OFFSET) & 0xFF);
    }

    /**
     * Reason code for an order request rejection or an order being frozen
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Reason code for an order request rejection or an order being frozen
     *
     * @return the value as it was sent
     */
    public short reasonCodeRaw() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * Symbol of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of a security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Auction number for an auction order, else zero
     *
     * @return the value
     */
    public short auctionNumber() {
        return Codec.getShortBE(buffer, offset + AUCTION_NUMBER_OFFSET);
    }

    /**
     * Counter party broker code of a negotiated trade order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView opBrokerId() {
        return opBrokerIdView.wrap(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Counter party broker code of a negotiated trade order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long opBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + OP_BROKER_ID_OFFSET);
    }

    /**
     * Whether the security is suspended; C if the broker is in closeout
     *
     * @return the character
     */
    public char suspended() {
        return (char) (buffer.getByte(offset + SUSPENDED_OFFSET) & 0xFF);
    }

    /**
     * Order number: a two digit stream number followed by a fourteen digit sequence number
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number: a two digit stream number followed by a fourteen digit sequence number
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Trader account number, or the broker code for the broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
     *
     * @return the value as it was sent
     */
    public short buySellRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Quantity to be disclosed to the market
     *
     * @return the value
     */
    public int disclosedVol() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_OFFSET);
    }

    /**
     * Disclosed volume remaining after trades
     *
     * @return the value
     */
    public int disclosedVolRemaining() {
        return Codec.getIntBE(buffer, offset + DISCLOSED_VOL_REMAINING_OFFSET);
    }

    /**
     * Total quantity remaining after trades
     *
     * @return the value
     */
    public int totalVolRemaining() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity of the order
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
     * Price of the order, multiplied by 100; zero for a market order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Trigger price of a stop loss order, multiplied by 100
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_PRICE_DECIMALS
     */
    public int triggerPrice() {
        return Codec.getIntBE(buffer, offset + TRIGGER_PRICE_OFFSET);
    }

    /**
     * Reverse leg settlement date of the contract
     *
     * @return the value
     */
    public int reverseLegSettlDate() {
        return Codec.getIntBE(buffer, offset + REVERSE_LEG_SETTL_DATE_OFFSET);
    }

    /**
     * Time the order was confirmed; zero on entry
     *
     * @return the value
     */
    public int entryDateTime() {
        return Codec.getIntBE(buffer, offset + ENTRY_DATE_TIME_OFFSET);
    }

    /**
     * Minimum fill quantity when the minimum fill attribute is set
     *
     * @return the value
     */
    public int minFillAon() {
        return Codec.getIntBE(buffer, offset + MIN_FILL_AON_OFFSET);
    }

    /**
     * Time the order was last modified, in seconds from midnight of January 1 1980
     *
     * @return the value
     */
    public int lastModified() {
        return Codec.getIntBE(buffer, offset + LAST_MODIFIED_OFFSET);
    }

    /**
     * Attributes of an order, packed into 2 bytes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedOne() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * Self trade prevention check
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsStpc() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReservedThree() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Filler
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFiller() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * The order has gone for a freeze
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * The order is modified
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * The order is traded partially or fully
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * The negotiated order found a matching order
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Minimum fill attribute
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Orders have the all or none attribute set
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Immediate or cancel attribute
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFok() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Good till cancel attribute
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Day attribute, the default
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Stop loss attribute
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOnStop() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMkt() {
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
     * Branch the broker belongs to
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * User ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member ID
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
     * Remarks the dealer enters about the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oeRemarks() {
        return oeRemarksView.wrap(buffer, offset + OE_REMARKS_OFFSET);
    }

    /**
     * Echo back field, returned as sent with no validation
     *
     * @return the value
     */
    public int transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET);
    }

    /**
     * Participant responsible for settling the trades through the custodians
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
    }

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     *
     * @return the value, or null when the protocol declares none for {@link #proClientRaw()}
     */
    public ProClient proClient() {
        return ProClient.get(proClientRaw());
    }

    /**
     * Whether the order is a client's, a broker's or a warehousing order
     *
     * @return the value as it was sent
     */
    public short proClientRaw() {
        return Codec.getShortBE(buffer, offset + PRO_CLIENT_OFFSET);
    }

    /**
     * Number of days in a settlement cycle
     *
     * @return the value
     */
    public short settlementPeriod() {
        return Codec.getShortBE(buffer, offset + SETTLEMENT_PERIOD_OFFSET);
    }

    /**
     * Pin code, branch and terminal of the dealer, followed by the algo, vendor and exchange digits
     *
     * @return the whole number the double carries, or -1 when {@link #nnfFieldRaw()} is no whole number from 0 to 2^53
     */
    public long nnfField() {
        double carried = nnfFieldRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Pin code, branch and terminal of the dealer, followed by the algo, vendor and exchange digits
     *
     * @return the double as it was sent
     */
    public double nnfFieldRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + NNF_FIELD_OFFSET));
    }

    /**
     * Time the order was written to the order book; zero on sending
     *
     * @return the whole number the double carries, or -1 when {@link #execTimeStampRaw()} is no whole number from 0 to 2^53
     */
    public long execTimeStamp() {
        double carried = execTimeStampRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Time the order was written to the order book; zero on sending
     *
     * @return the double as it was sent
     */
    public double execTimeStampRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + EXEC_TIME_STAMP_OFFSET));
    }

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderType() {
        return orderTypeView.wrap(buffer, offset + ORDER_TYPE_OFFSET);
    }

    /**
     * Blank for a normal order, RC for a recall order and RP for a repay order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ORDER_TYPE_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantType participantType = participantType();
        if (participantType == null) {
            builder.append("participantType=").append(participantTypeRaw());
        }
        else {
            builder.append("participantType=").append(participantType.name());
        }
        builder.append(", competitorPeriod=").append(competitorPeriod());
        builder.append(", solicitorPeriod=").append(solicitorPeriod());
        ModCxlBy modCxlBy = modCxlBy();
        if (modCxlBy == null) {
            builder.append(", modCxlBy=").append(modCxlByRaw());
        }
        else {
            builder.append(", modCxlBy=").append(modCxlBy.name());
        }
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", auctionNumber=").append(auctionNumber());
        builder.append(", opBrokerId=").append(opBrokerId());
        builder.append(", suspended=").append(suspended());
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
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", disclosedVol=").append(disclosedVol());
        builder.append(", disclosedVolRemaining=").append(disclosedVolRemaining());
        builder.append(", totalVolRemaining=").append(totalVolRemaining());
        builder.append(", volume=").append(volume());
        builder.append(", volumeFilledToday=").append(volumeFilledToday());
        builder.append(", price=").append(price());
        builder.append(", triggerPrice=").append(triggerPrice());
        builder.append(", reverseLegSettlDate=").append(reverseLegSettlDate());
        builder.append(", entryDateTime=").append(entryDateTime());
        builder.append(", minFillAon=").append(minFillAon());
        builder.append(", lastModified=").append(lastModified());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", branchId=").append(branchId());
        builder.append(", traderId=").append(traderId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", oeRemarks=").append(oeRemarks());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", settlor=").append(settlor());
        ProClient proClient = proClient();
        if (proClient == null) {
            builder.append(", proClient=").append(proClientRaw());
        }
        else {
            builder.append(", proClient=").append(proClient.name());
        }
        builder.append(", settlementPeriod=").append(settlementPeriod());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        long execTimeStamp = execTimeStamp();
        if (execTimeStamp < 0) {
            builder.append(", execTimeStamp=").append(execTimeStampRaw());
        }
        else {
            builder.append(", execTimeStamp=").append(execTimeStamp);
        }
        builder.append(", orderType=").append(orderType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
