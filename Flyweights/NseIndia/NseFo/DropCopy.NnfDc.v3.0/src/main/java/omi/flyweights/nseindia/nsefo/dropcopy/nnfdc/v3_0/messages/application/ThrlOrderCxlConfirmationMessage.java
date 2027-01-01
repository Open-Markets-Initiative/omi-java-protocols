package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.BookType;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.BuySell;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums.OpenClose;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the ThrlOrderCxlConfirmationMessage message from the DropCopy protocol.
 *
 * <p>
 * Confirms a three leg order cancellation
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ThrlOrderCxlConfirmationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Thrl Order Cxl Confirmation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 132;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 12;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 14;

    /**
     * Where {@link #totalVolRemaining()} starts, from the message's start.
     */
    public static final int TOTAL_VOL_REMAINING_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #stOrderFlags()} starts, from the message's start.
     */
    public static final int ST_ORDER_FLAGS_OFFSET = 24;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 26;

    /**
     * Where {@link #nnfField()} starts, from the message's start.
     */
    public static final int NNF_FIELD_OFFSET = 30;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 38;

    /**
     * Where {@link #activityTimeInNanos()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_IN_NANOS_OFFSET = 42;

    /**
     * Where {@link #pan()} starts, from the message's start.
     */
    public static final int PAN_OFFSET = 50;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 60;

    /**
     * Where {@link #proClient()} starts, from the message's start.
     */
    public static final int PRO_CLIENT_OFFSET = 70;

    /**
     * Where {@link #segmentChar()} starts, from the message's start.
     */
    public static final int SEGMENT_CHAR_OFFSET = 71;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 72;

    /**
     * Where {@link #settlor()} starts, from the message's start.
     */
    public static final int SETTLOR_OFFSET = 74;

    /**
     * Where {@link #priceDiff()} starts, from the message's start.
     */
    public static final int PRICE_DIFF_OFFSET = 86;

    /**
     * The decimal places of {@link #priceDiff()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DIFF_DECIMALS = 2;

    /**
     * Where {@link #referenceId()} starts, from the message's start.
     */
    public static final int REFERENCE_ID_OFFSET = 90;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 94;

    /**
     * Where {@link #msSpdLegInfoLeg2Token()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_TOKEN_OFFSET = 96;

    /**
     * Where {@link #msSpdLegInfoLeg2BuySell()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_BUY_SELL_OFFSET = 100;

    /**
     * Where {@link #msSpdLegInfoLeg2TotalVolRemaining()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_TOTAL_VOL_REMAINING_OFFSET = 102;

    /**
     * Where {@link #msSpdLegInfoLeg2Volume()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_VOLUME_OFFSET = 106;

    /**
     * Where {@link #msSpdLegInfoLeg2StOrderFlags()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_ST_ORDER_FLAGS_OFFSET = 110;

    /**
     * Where {@link #msSpdLegInfoLeg2OpenClose()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_2_OPEN_CLOSE_OFFSET = 112;

    /**
     * Where {@link #msSpdLegInfoLeg3Token()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_TOKEN_OFFSET = 114;

    /**
     * Where {@link #msSpdLegInfoLeg3BuySell()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_BUY_SELL_OFFSET = 118;

    /**
     * Where {@link #msSpdLegInfoLeg3TotalVolRemaining()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_TOTAL_VOL_REMAINING_OFFSET = 120;

    /**
     * Where {@link #msSpdLegInfoLeg3Volume()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_VOLUME_OFFSET = 124;

    /**
     * Where {@link #msSpdLegInfoLeg3StOrderFlags()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_ST_ORDER_FLAGS_OFFSET = 128;

    /**
     * Where {@link #msSpdLegInfoLeg3OpenClose()} starts, from the message's start.
     */
    public static final int MS_SPD_LEG_INFO_LEG_3_OPEN_CLOSE_OFFSET = 130;

    private final TextView panView = new TextView(10, (byte) ' ', false, true);

    private final TextView accountNumberView = new TextView(10, (byte) ' ', false, true);

    private final TextView settlorView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ThrlOrderCxlConfirmationMessage() {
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
     * Contract descriptor of the contract, which is what the validations are done on
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Order number of the first leg
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the first leg
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Regular lot order or special terms order
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Regular lot order or special terms order
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Whether the first leg is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Whether the first leg is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short buySellRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int totalVolRemaining() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity for which the order is placed, in multiples of the regular lot
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Terms attached to the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stOrderFlags() {
        return Codec.getShortBE(buffer, offset + ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order has been matched
     *
     * @return bit 0 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMatchedInd() {
        return (stOrderFlags() & 1L) != 0L;
    }

    /**
     * Order has traded
     *
     * @return bit 1 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsTraded() {
        return ((stOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order has been modified
     *
     * @return bit 2 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsModified() {
        return ((stOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Order is frozen for Nse Control to release
     *
     * @return bit 3 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsFrozen() {
        return ((stOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Set for a trade in the call auction 2 market, and zero for a normal market trade or a pre open carried forward order. Applicable for the Capital Market segment only
     *
     * @return bit 4 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsPreopen() {
        return ((stOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Book or cancel order
     *
     * @return bit 5 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsBoc() {
        return ((stOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Self trade prevention check
     *
     * @return bit 6 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsStpc() {
        return ((stOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved. Named by its position in the container, and qualified by that container: a bare Reserved bit collapses onto the one byte Reserved field the order and spread bodies carry, which is bytes rather than bits
     *
     * @return bit 7 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOrderFlagsReserved() {
        return ((stOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * At the opening order
     *
     * @return bit 8 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAto() {
        return ((stOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 9 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMkt() {
        return ((stOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Stop loss order, triggered on its trigger price
     *
     * @return bit 10 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsOnStop() {
        return ((stOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order
     *
     * @return bit 11 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsDay() {
        return ((stOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Good till cancelled order
     *
     * @return bit 12 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsGtc() {
        return ((stOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Immediate or cancel order
     *
     * @return bit 13 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsIoc() {
        return ((stOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * All or none order
     *
     * @return bit 14 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsAon() {
        return ((stOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Minimum fill order
     *
     * @return bit 15 of {@link #stOrderFlags()}
     */
    public boolean stOrderFlagsMf() {
        return ((stOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * User Id
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the whole number the double carries, or -1 when {@link #nnfFieldRaw()} is no whole number from 0 to 2^53
     */
    public long nnfField() {
        double carried = nnfFieldRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Fifteen digit unique identifier for the product, populated only on Trade Confirmation
     *
     * @return the double as it was sent
     */
    public double nnfFieldRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + NNF_FIELD_OFFSET));
    }

    /**
     * Algo Id issued by the exchange, zero for a non algo order
     *
     * @return the value
     */
    public int algoId() {
        return Codec.getIntBE(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Activity time in nanoseconds
     *
     * @return the value
     */
    public long activityTimeInNanos() {
        return Codec.getLongBE(buffer, offset + ACTIVITY_TIME_IN_NANOS_OFFSET);
    }

    /**
     * Permanent Account Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pan() {
        return panView.wrap(buffer, offset + PAN_OFFSET);
    }

    /**
     * Trader account number, blank for a broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * Whether the order is entered on behalf of a client or the broker
     *
     * @return the character
     */
    public char proClient() {
        return (char) (buffer.getByte(offset + PRO_CLIENT_OFFSET) & 0xFF);
    }

    /**
     * Business segment the order belongs to
     *
     * @return the character
     */
    public char segmentChar() {
        return (char) (buffer.getByte(offset + SEGMENT_CHAR_OFFSET) & 0xFF);
    }

    /**
     * Open or close order indicator
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Open or close order indicator
     *
     * @return the value as it was sent
     */
    public char openCloseRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Participant responsible for settling the trades through the custodian, blank for a broker's own order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlor() {
        return settlorView.wrap(buffer, offset + SETTLOR_OFFSET);
    }

    /**
     * Difference between the prices at which leg two and leg one should trade, used for a spread order only
     *
     * @return the raw integer, the value times ten to the power of PRICE_DIFF_DECIMALS
     */
    public int priceDiff() {
        return Codec.getIntBE(buffer, offset + PRICE_DIFF_OFFSET);
    }

    /**
     * Echoed back as received in the respective order packet's ReferenceId
     *
     * @return the value
     */
    public int referenceId() {
        return Codec.getIntBE(buffer, offset + REFERENCE_ID_OFFSET);
    }

    /**
     * Reason code for the give up packets
     *
     * @return the value
     */
    public short reasonCode() {
        return Codec.getShortBE(buffer, offset + REASON_CODE_OFFSET);
    }

    /**
     * Contract descriptor of the contract, which is what the validations are done on
     *
     * @return the value
     */
    public int msSpdLegInfoLeg2Token() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_2_TOKEN_OFFSET);
    }

    /**
     * Whether the leg is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #msSpdLegInfoLeg2BuySellRaw()}
     */
    public BuySell msSpdLegInfoLeg2BuySell() {
        return BuySell.get(msSpdLegInfoLeg2BuySellRaw());
    }

    /**
     * Whether the leg is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short msSpdLegInfoLeg2BuySellRaw() {
        return Codec.getShortBE(buffer, offset + MS_SPD_LEG_INFO_LEG_2_BUY_SELL_OFFSET);
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int msSpdLegInfoLeg2TotalVolRemaining() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_2_TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity of the order placed, in multiples of the regular lot
     *
     * @return the value
     */
    public int msSpdLegInfoLeg2Volume() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_2_VOLUME_OFFSET);
    }

    /**
     * Terms attached to the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short msSpdLegInfoLeg2StOrderFlags() {
        return Codec.getShortBE(buffer, offset + MS_SPD_LEG_INFO_LEG_2_ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order has been matched
     *
     * @return bit 0 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsMatchedInd() {
        return (msSpdLegInfoLeg2StOrderFlags() & 1L) != 0L;
    }

    /**
     * Order has traded
     *
     * @return bit 1 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsTraded() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order has been modified
     *
     * @return bit 2 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsModified() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Order is frozen for Nse Control to release
     *
     * @return bit 3 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsFrozen() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Set for a trade in the call auction 2 market, and zero for a normal market trade or a pre open carried forward order. Applicable for the Capital Market segment only
     *
     * @return bit 4 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsPreopen() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Book or cancel order
     *
     * @return bit 5 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsBoc() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Self trade prevention check
     *
     * @return bit 6 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsStpc() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved. Named by its position in the container, and qualified by that container: a bare Reserved bit collapses onto the one byte Reserved field the order and spread bodies carry, which is bytes rather than bits
     *
     * @return bit 7 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsOrderFlagsReserved() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * At the opening order
     *
     * @return bit 8 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsAto() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 9 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsMkt() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Stop loss order, triggered on its trigger price
     *
     * @return bit 10 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsOnStop() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order
     *
     * @return bit 11 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsDay() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Good till cancelled order
     *
     * @return bit 12 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsGtc() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Immediate or cancel order
     *
     * @return bit 13 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsIoc() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * All or none order
     *
     * @return bit 14 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsAon() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Minimum fill order
     *
     * @return bit 15 of {@link #msSpdLegInfoLeg2StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg2StOrderFlagsMf() {
        return ((msSpdLegInfoLeg2StOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Open or close order indicator
     *
     * @return the value, or null when the protocol declares none for {@link #msSpdLegInfoLeg2OpenCloseRaw()}
     */
    public OpenClose msSpdLegInfoLeg2OpenClose() {
        return OpenClose.get(msSpdLegInfoLeg2OpenCloseRaw());
    }

    /**
     * Open or close order indicator
     *
     * @return the value as it was sent
     */
    public char msSpdLegInfoLeg2OpenCloseRaw() {
        return (char) (buffer.getByte(offset + MS_SPD_LEG_INFO_LEG_2_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Contract descriptor of the contract, which is what the validations are done on
     *
     * @return the value
     */
    public int msSpdLegInfoLeg3Token() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_3_TOKEN_OFFSET);
    }

    /**
     * Whether the leg is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #msSpdLegInfoLeg3BuySellRaw()}
     */
    public BuySell msSpdLegInfoLeg3BuySell() {
        return BuySell.get(msSpdLegInfoLeg3BuySellRaw());
    }

    /**
     * Whether the leg is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short msSpdLegInfoLeg3BuySellRaw() {
        return Codec.getShortBE(buffer, offset + MS_SPD_LEG_INFO_LEG_3_BUY_SELL_OFFSET);
    }

    /**
     * Total quantity remaining from the original quantity after trades
     *
     * @return the value
     */
    public int msSpdLegInfoLeg3TotalVolRemaining() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_3_TOTAL_VOL_REMAINING_OFFSET);
    }

    /**
     * Quantity of the order placed, in multiples of the regular lot
     *
     * @return the value
     */
    public int msSpdLegInfoLeg3Volume() {
        return Codec.getIntBE(buffer, offset + MS_SPD_LEG_INFO_LEG_3_VOLUME_OFFSET);
    }

    /**
     * Terms attached to the order
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short msSpdLegInfoLeg3StOrderFlags() {
        return Codec.getShortBE(buffer, offset + MS_SPD_LEG_INFO_LEG_3_ST_ORDER_FLAGS_OFFSET);
    }

    /**
     * Order has been matched
     *
     * @return bit 0 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsMatchedInd() {
        return (msSpdLegInfoLeg3StOrderFlags() & 1L) != 0L;
    }

    /**
     * Order has traded
     *
     * @return bit 1 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsTraded() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Order has been modified
     *
     * @return bit 2 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsModified() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Order is frozen for Nse Control to release
     *
     * @return bit 3 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsFrozen() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Set for a trade in the call auction 2 market, and zero for a normal market trade or a pre open carried forward order. Applicable for the Capital Market segment only
     *
     * @return bit 4 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsPreopen() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Book or cancel order
     *
     * @return bit 5 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsBoc() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Self trade prevention check
     *
     * @return bit 6 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsStpc() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved. Named by its position in the container, and qualified by that container: a bare Reserved bit collapses onto the one byte Reserved field the order and spread bodies carry, which is bytes rather than bits
     *
     * @return bit 7 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsOrderFlagsReserved() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * At the opening order
     *
     * @return bit 8 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsAto() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 8) & 1L) != 0L;
    }

    /**
     * Market order
     *
     * @return bit 9 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsMkt() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 9) & 1L) != 0L;
    }

    /**
     * Stop loss order, triggered on its trigger price
     *
     * @return bit 10 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsOnStop() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 10) & 1L) != 0L;
    }

    /**
     * Day order
     *
     * @return bit 11 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsDay() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 11) & 1L) != 0L;
    }

    /**
     * Good till cancelled order
     *
     * @return bit 12 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsGtc() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * Immediate or cancel order
     *
     * @return bit 13 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsIoc() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * All or none order
     *
     * @return bit 14 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsAon() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * Minimum fill order
     *
     * @return bit 15 of {@link #msSpdLegInfoLeg3StOrderFlags()}
     */
    public boolean msSpdLegInfoLeg3StOrderFlagsMf() {
        return ((msSpdLegInfoLeg3StOrderFlags() >>> 15) & 1L) != 0L;
    }

    /**
     * Open or close order indicator
     *
     * @return the value, or null when the protocol declares none for {@link #msSpdLegInfoLeg3OpenCloseRaw()}
     */
    public OpenClose msSpdLegInfoLeg3OpenClose() {
        return OpenClose.get(msSpdLegInfoLeg3OpenCloseRaw());
    }

    /**
     * Open or close order indicator
     *
     * @return the value as it was sent
     */
    public char msSpdLegInfoLeg3OpenCloseRaw() {
        return (char) (buffer.getByte(offset + MS_SPD_LEG_INFO_LEG_3_OPEN_CLOSE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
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
        builder.append(", totalVolRemaining=").append(totalVolRemaining());
        builder.append(", volume=").append(volume());
        builder.append(", stOrderFlags=").append(stOrderFlags());
        builder.append(", traderId=").append(traderId());
        long nnfField = nnfField();
        if (nnfField < 0) {
            builder.append(", nnfField=").append(nnfFieldRaw());
        }
        else {
            builder.append(", nnfField=").append(nnfField);
        }
        builder.append(", algoId=").append(algoId());
        builder.append(", activityTimeInNanos=").append(activityTimeInNanos());
        builder.append(", pan=").append(pan());
        builder.append(", accountNumber=").append(accountNumber());
        builder.append(", proClient=").append(proClient());
        builder.append(", segmentChar=").append(segmentChar());
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", settlor=").append(settlor());
        builder.append(", priceDiff=").append(priceDiff());
        builder.append(", referenceId=").append(referenceId());
        builder.append(", reasonCode=").append(reasonCode());
        builder.append(", msSpdLegInfoLeg2Token=").append(msSpdLegInfoLeg2Token());
        BuySell msSpdLegInfoLeg2BuySell = msSpdLegInfoLeg2BuySell();
        if (msSpdLegInfoLeg2BuySell == null) {
            builder.append(", msSpdLegInfoLeg2BuySell=").append(msSpdLegInfoLeg2BuySellRaw());
        }
        else {
            builder.append(", msSpdLegInfoLeg2BuySell=").append(msSpdLegInfoLeg2BuySell.name());
        }
        builder.append(", msSpdLegInfoLeg2TotalVolRemaining=").append(msSpdLegInfoLeg2TotalVolRemaining());
        builder.append(", msSpdLegInfoLeg2Volume=").append(msSpdLegInfoLeg2Volume());
        builder.append(", msSpdLegInfoLeg2StOrderFlags=").append(msSpdLegInfoLeg2StOrderFlags());
        OpenClose msSpdLegInfoLeg2OpenClose = msSpdLegInfoLeg2OpenClose();
        if (msSpdLegInfoLeg2OpenClose == null) {
            builder.append(", msSpdLegInfoLeg2OpenClose=").append(msSpdLegInfoLeg2OpenCloseRaw());
        }
        else {
            builder.append(", msSpdLegInfoLeg2OpenClose=").append(msSpdLegInfoLeg2OpenClose.name());
        }
        builder.append(", msSpdLegInfoLeg3Token=").append(msSpdLegInfoLeg3Token());
        BuySell msSpdLegInfoLeg3BuySell = msSpdLegInfoLeg3BuySell();
        if (msSpdLegInfoLeg3BuySell == null) {
            builder.append(", msSpdLegInfoLeg3BuySell=").append(msSpdLegInfoLeg3BuySellRaw());
        }
        else {
            builder.append(", msSpdLegInfoLeg3BuySell=").append(msSpdLegInfoLeg3BuySell.name());
        }
        builder.append(", msSpdLegInfoLeg3TotalVolRemaining=").append(msSpdLegInfoLeg3TotalVolRemaining());
        builder.append(", msSpdLegInfoLeg3Volume=").append(msSpdLegInfoLeg3Volume());
        builder.append(", msSpdLegInfoLeg3StOrderFlags=").append(msSpdLegInfoLeg3StOrderFlags());
        OpenClose msSpdLegInfoLeg3OpenClose = msSpdLegInfoLeg3OpenClose();
        if (msSpdLegInfoLeg3OpenClose == null) {
            builder.append(", msSpdLegInfoLeg3OpenClose=").append(msSpdLegInfoLeg3OpenCloseRaw());
        }
        else {
            builder.append(", msSpdLegInfoLeg3OpenClose=").append(msSpdLegInfoLeg3OpenClose.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
