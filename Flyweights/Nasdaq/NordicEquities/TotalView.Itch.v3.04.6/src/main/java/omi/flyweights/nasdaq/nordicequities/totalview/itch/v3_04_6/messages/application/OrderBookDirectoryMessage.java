package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.enums.FinancialProduct;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.enums.PriceNotation;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Message;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.TextView;

/**
 * Represents the OrderBookDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * Disseminated for all active order books at the start of each trading day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 10;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 14;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 30;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 42;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 43;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 46;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 50;

    /**
     * Where {@link #noteCodesBitField1()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_1_OFFSET = 52;

    /**
     * Where {@link #noteCodesBitField2()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_2_OFFSET = 53;

    /**
     * Where {@link #noteCodesBitField3()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_3_OFFSET = 54;

    /**
     * Where {@link #noteCodesBitField4()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_4_OFFSET = 55;

    /**
     * Where {@link #noteCodesBitField5()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_5_OFFSET = 56;

    /**
     * Where {@link #noteCodesBitField6()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_6_OFFSET = 57;

    /**
     * Where {@link #noteCodesBitField7()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_7_OFFSET = 58;

    /**
     * Where {@link #noteCodesBitField8()} starts, from the message's start.
     */
    public static final int NOTE_CODES_BIT_FIELD_8_OFFSET = 59;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 60;

    /**
     * Where {@link #nordicMidMic()} starts, from the message's start.
     */
    public static final int NORDIC_MID_MIC_OFFSET = 64;

    /**
     * Where {@link #aodMic()} starts, from the message's start.
     */
    public static final int AOD_MIC_OFFSET = 68;

    /**
     * Where {@link #notationOfQty()} starts, from the message's start.
     */
    public static final int NOTATION_OF_QTY_OFFSET = 72;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 76;

    /**
     * The decimal places of {@link #notionalAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_AMOUNT_DECIMALS = 5;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 84;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 87;

    /**
     * Where {@link #multiplierForCalculatingQuantityInMeasurementUnit()} starts, from the message's start.
     */
    public static final int MULTIPLIER_FOR_CALCULATING_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET = 88;

    /**
     * The decimal places of {@link #multiplierForCalculatingQuantityInMeasurementUnit()}: its raw integer is the value times ten to this power.
     */
    public static final int MULTIPLIER_FOR_CALCULATING_QUANTITY_IN_MEASUREMENT_UNIT_DECIMALS = 6;

    /**
     * Where {@link #pureStreamMic()} starts, from the message's start.
     */
    public static final int PURE_STREAM_MIC_OFFSET = 96;

    private final TextView symbolView = new TextView(16, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    private final TextView nordicMidMicView = new TextView(4, (byte) ' ', false, true);

    private final TextView aodMicView = new TextView(4, (byte) ' ', false, true);

    private final TextView notationOfQtyView = new TextView(4, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView pureStreamMicView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookDirectoryMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Human readable name of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Isin code identifying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Type of financial product
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Type of financial product
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Venue Mic if a lit order book applies
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Venue Mic if a lit order book applies
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market segment this order book belongs to
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getShortBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField1() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_1_OFFSET);
    }

    /**
     * Nm New Market Company
     *
     * @return bit 0 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1NmNewMarketCompany() {
        return (noteCodesBitField1() & 1L) != 0L;
    }

    /**
     * Xr Excluding Participating In Rights
     *
     * @return bit 1 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1XrExcludingParticipatingInRights() {
        return ((noteCodesBitField1() >>> 1) & 1L) != 0L;
    }

    /**
     * Sp Excluding Participating In Split
     *
     * @return bit 2 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1SpExcludingParticipatingInSplit() {
        return ((noteCodesBitField1() >>> 2) & 1L) != 0L;
    }

    /**
     * Po Company Subject To Public Offer
     *
     * @return bit 3 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1PoCompanySubjectToPublicOffer() {
        return ((noteCodesBitField1() >>> 3) & 1L) != 0L;
    }

    /**
     * Ud Under Drawing
     *
     * @return bit 4 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1UdUnderDrawing() {
        return ((noteCodesBitField1() >>> 4) & 1L) != 0L;
    }

    /**
     * Sr Excluding Comb Split And Issue Rights
     *
     * @return bit 5 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1SrExcludingCombSplitAndIssueRights() {
        return ((noteCodesBitField1() >>> 5) & 1L) != 0L;
    }

    /**
     * Ul Un Listed
     *
     * @return bit 6 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1UlUnListed() {
        return ((noteCodesBitField1() >>> 6) & 1L) != 0L;
    }

    /**
     * Wi When Issued
     *
     * @return bit 7 of {@link #noteCodesBitField1()}
     */
    public boolean noteCodesBitField1WiWhenIssued() {
        return ((noteCodesBitField1() >>> 7) & 1L) != 0L;
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField2() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_2_OFFSET);
    }

    /**
     * Br Company Bankruptcy
     *
     * @return bit 0 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2BrCompanyBankruptcy() {
        return (noteCodesBitField2() & 1L) != 0L;
    }

    /**
     * Su Suspension
     *
     * @return bit 1 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2SuSuspension() {
        return ((noteCodesBitField2() >>> 1) & 1L) != 0L;
    }

    /**
     * Rl Removal From Listing In Process
     *
     * @return bit 2 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2RlRemovalFromListingInProcess() {
        return ((noteCodesBitField2() >>> 2) & 1L) != 0L;
    }

    /**
     * Sl Other Surveillance List Reason
     *
     * @return bit 3 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2SlOtherSurveillanceListReason() {
        return ((noteCodesBitField2() >>> 3) & 1L) != 0L;
    }

    /**
     * To A Significant Reverse Takeover Pending
     *
     * @return bit 4 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2ToASignificantReverseTakeoverPending() {
        return ((noteCodesBitField2() >>> 4) & 1L) != 0L;
    }

    /**
     * Cs Cent Shares
     *
     * @return bit 5 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2CsCentShares() {
        return ((noteCodesBitField2() >>> 5) & 1L) != 0L;
    }

    /**
     * Rs Reversed Split
     *
     * @return bit 6 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2RsReversedSplit() {
        return ((noteCodesBitField2() >>> 6) & 1L) != 0L;
    }

    /**
     * Bs Excluding Comb Bonus Split
     *
     * @return bit 7 of {@link #noteCodesBitField2()}
     */
    public boolean noteCodesBitField2BsExcludingCombBonusSplit() {
        return ((noteCodesBitField2() >>> 7) & 1L) != 0L;
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField3() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_3_OFFSET);
    }

    /**
     * Ss Excluding Comb Split Redemption Share
     *
     * @return bit 0 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3SsExcludingCombSplitRedemptionShare() {
        return (noteCodesBitField3() & 1L) != 0L;
    }

    /**
     * Fn First North Company
     *
     * @return bit 1 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3FnFirstNorthCompany() {
        return ((noteCodesBitField3() >>> 1) & 1L) != 0L;
    }

    /**
     * Ob Observation Status
     *
     * @return bit 2 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3ObObservationStatus() {
        return ((noteCodesBitField3() >>> 2) & 1L) != 0L;
    }

    /**
     * Xd Excluding Dividend
     *
     * @return bit 3 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3XdExcludingDividend() {
        return ((noteCodesBitField3() >>> 3) & 1L) != 0L;
    }

    /**
     * Fe Foreign Non Eueea Entity
     *
     * @return bit 4 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3FeForeignNonEueeaEntity() {
        return ((noteCodesBitField3() >>> 4) & 1L) != 0L;
    }

    /**
     * So Sold Out Buy Back
     *
     * @return bit 5 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3SoSoldOutBuyBack() {
        return ((noteCodesBitField3() >>> 5) & 1L) != 0L;
    }

    /**
     * Sk Soft Knock
     *
     * @return bit 6 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3SkSoftKnock() {
        return ((noteCodesBitField3() >>> 6) & 1L) != 0L;
    }

    /**
     * Kb Knock Out Buy Back
     *
     * @return bit 7 of {@link #noteCodesBitField3()}
     */
    public boolean noteCodesBitField3KbKnockOutBuyBack() {
        return ((noteCodesBitField3() >>> 7) & 1L) != 0L;
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField4() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_4_OFFSET);
    }

    /**
     * Bb Buy Back
     *
     * @return bit 0 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4BbBuyBack() {
        return (noteCodesBitField4() & 1L) != 0L;
    }

    /**
     * Reserved 23
     *
     * @return bits 1 through 2 of {@link #noteCodesBitField4()}
     */
    public int noteCodesBitField4Reserved23() {
        return (int) ((noteCodesBitField4() >>> 1) & 0x3L);
    }

    /**
     * Ce Capped By Esma
     *
     * @return bit 3 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4CeCappedByEsma() {
        return ((noteCodesBitField4() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved 5
     *
     * @return bit 4 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4Reserved5() {
        return ((noteCodesBitField4() >>> 4) & 1L) != 0L;
    }

    /**
     * Pd Price Discrepancy Historical Average Share Classes
     *
     * @return bit 5 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4PdPriceDiscrepancyHistoricalAverageShareClasses() {
        return ((noteCodesBitField4() >>> 5) & 1L) != 0L;
    }

    /**
     * Sm Stressed Market
     *
     * @return bit 6 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4SmStressedMarket() {
        return ((noteCodesBitField4() >>> 6) & 1L) != 0L;
    }

    /**
     * Ew Market Wide Exceptional Circumstance
     *
     * @return bit 7 of {@link #noteCodesBitField4()}
     */
    public boolean noteCodesBitField4EwMarketWideExceptionalCircumstance() {
        return ((noteCodesBitField4() >>> 7) & 1L) != 0L;
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField5() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_5_OFFSET);
    }

    /**
     * Em Exceptional Circumstances Related To Market Maker
     *
     * @return bit 0 of {@link #noteCodesBitField5()}
     */
    public boolean noteCodesBitField5EmExceptionalCircumstancesRelatedToMarketMaker() {
        return (noteCodesBitField5() & 1L) != 0L;
    }

    /**
     * Un Underlying Not Quoted
     *
     * @return bit 1 of {@link #noteCodesBitField5()}
     */
    public boolean noteCodesBitField5UnUnderlyingNotQuoted() {
        return ((noteCodesBitField5() >>> 1) & 1L) != 0L;
    }

    /**
     * Da Digital Asset
     *
     * @return bit 2 of {@link #noteCodesBitField5()}
     */
    public boolean noteCodesBitField5DaDigitalAsset() {
        return ((noteCodesBitField5() >>> 2) & 1L) != 0L;
    }

    /**
     * Kn Knock Out Buy Back Into Next Trading Day
     *
     * @return bit 3 of {@link #noteCodesBitField5()}
     */
    public boolean noteCodesBitField5KnKnockOutBuyBackIntoNextTradingDay() {
        return ((noteCodesBitField5() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 4 through 7 of {@link #noteCodesBitField5()}
     */
    public int noteCodesBitField5Reserved() {
        return (int) ((noteCodesBitField5() >>> 4) & 0xFL);
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField6() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_6_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #noteCodesBitField6()}
     */
    public int noteCodesBitField6Reserved() {
        return (int) (noteCodesBitField6() & 0xFFL);
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField7() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_7_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #noteCodesBitField7()}
     */
    public int noteCodesBitField7Reserved() {
        return (int) (noteCodesBitField7() & 0xFFL);
    }

    /**
     * Note codes, logical Or is used to identify multiple note codes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte noteCodesBitField8() {
        return buffer.getByte(offset + NOTE_CODES_BIT_FIELD_8_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #noteCodesBitField8()}
     */
    public int noteCodesBitField8Reserved() {
        return (int) (noteCodesBitField8() & 0xFFL);
    }

    /**
     * Number of shares representing a round lot
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Venue Mic if a Nordic At Mid order book applies
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nordicMidMic() {
        return nordicMidMicView.wrap(buffer, offset + NORDIC_MID_MIC_OFFSET);
    }

    /**
     * Venue Mic if a Nordic At Mid order book applies
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nordicMidMicRaw() {
        return (Codec.getIntBE(buffer, offset + NORDIC_MID_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Venue Mic if an auction on demand order book applies
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aodMic() {
        return aodMicView.wrap(buffer, offset + AOD_MIC_OFFSET);
    }

    /**
     * Venue Mic if an auction on demand order book applies
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aodMicRaw() {
        return (Codec.getIntBE(buffer, offset + AOD_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Measurement units the quantity is expressed in
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notationOfQty() {
        return notationOfQtyView.wrap(buffer, offset + NOTATION_OF_QTY_OFFSET);
    }

    /**
     * Measurement units the quantity is expressed in
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long notationOfQtyRaw() {
        return (Codec.getIntBE(buffer, offset + NOTATION_OF_QTY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Notional amount if specified
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_AMOUNT_DECIMALS
     */
    public long notionalAmount() {
        return Codec.getLongBE(buffer, offset + NOTIONAL_AMOUNT_OFFSET);
    }

    /**
     * Currency of the notional amount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency of the notional amount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Populated with M if price is monetary value
     *
     * @return the value, or null when the protocol declares none for {@link #priceNotationRaw()}
     */
    public PriceNotation priceNotation() {
        return PriceNotation.get(priceNotationRaw());
    }

    /**
     * Populated with M if price is monetary value
     *
     * @return the value as it was sent
     */
    public char priceNotationRaw() {
        return (char) (buffer.getByte(offset + PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * Multiplier to calculate quantity in measurement units
     *
     * @return the raw integer, the value times ten to the power of MULTIPLIER_FOR_CALCULATING_QUANTITY_IN_MEASUREMENT_UNIT_DECIMALS
     */
    public long multiplierForCalculatingQuantityInMeasurementUnit() {
        return Codec.getLongBE(buffer, offset + MULTIPLIER_FOR_CALCULATING_QUANTITY_IN_MEASUREMENT_UNIT_OFFSET);
    }

    /**
     * Venue Mic if a PureStream order book applies
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pureStreamMic() {
        return pureStreamMicView.wrap(buffer, offset + PURE_STREAM_MIC_OFFSET);
    }

    /**
     * Venue Mic if a PureStream order book applies
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long pureStreamMicRaw() {
        return (Codec.getIntBE(buffer, offset + PURE_STREAM_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", symbol=").append(symbol());
        builder.append(", isin=").append(isin());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", mic=").append(mic());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noteCodesBitField1=").append(noteCodesBitField1());
        builder.append(", noteCodesBitField2=").append(noteCodesBitField2());
        builder.append(", noteCodesBitField3=").append(noteCodesBitField3());
        builder.append(", noteCodesBitField4=").append(noteCodesBitField4());
        builder.append(", noteCodesBitField5=").append(noteCodesBitField5());
        builder.append(", noteCodesBitField6=").append(noteCodesBitField6());
        builder.append(", noteCodesBitField7=").append(noteCodesBitField7());
        builder.append(", noteCodesBitField8=").append(noteCodesBitField8());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", nordicMidMic=").append(nordicMidMic());
        builder.append(", aodMic=").append(aodMic());
        builder.append(", notationOfQty=").append(notationOfQty());
        builder.append(", notionalAmount=").append(Long.toUnsignedString(notionalAmount()));
        builder.append(", currency=").append(currency());
        PriceNotation priceNotation = priceNotation();
        if (priceNotation == null) {
            builder.append(", priceNotation=").append(priceNotationRaw());
        }
        else {
            builder.append(", priceNotation=").append(priceNotation.name());
        }
        builder.append(", multiplierForCalculatingQuantityInMeasurementUnit=").append(Long.toUnsignedString(multiplierForCalculatingQuantityInMeasurementUnit()));
        builder.append(", pureStreamMic=").append(pureStreamMic());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
