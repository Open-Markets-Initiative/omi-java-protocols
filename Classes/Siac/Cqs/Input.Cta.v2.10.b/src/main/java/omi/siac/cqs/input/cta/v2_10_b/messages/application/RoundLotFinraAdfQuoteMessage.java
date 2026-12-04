package omi.siac.cqs.input.cta.v2_10_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cqs.input.cta.v2_10_b.fields.ClearPriorOddLotQuotesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.CountOfOddLotBidAppendagesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.CountOfOddLotOfferAppendagesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestBidMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestBidPriceField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestBidQuoteConditionField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestBidSizeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestOfferMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestOfferPriceField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestOfferQuoteConditionField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraBestOfferSizeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.FinraMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_10_b.fields.MarketConditionField;
import omi.siac.cqs.input.cta.v2_10_b.fields.QuoteConditionField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RetailInterestIndicatorField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotBidPriceField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotBidSizeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotOfferPriceField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotOfferSizeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SecuritySymbolField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SettlementConditionField;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.structs.Timestamp;
import omi.siac.cqs.input.cta.v2_10_b.types.Field;
import omi.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.siac.cqs.input.cta.v2_10_b.types.PrintOptions;

/**
 * Represents the RoundLotFinraAdfQuoteMessage message from the Input protocol.
 *
 * <p>Used only by FINRA ADF to identify the FINRA Best Bid and Best Offer for Market Makers inclusive of changes to any existing FINRA BBO. Odd lot quotes can be included via optional Odd Lot Extended Quote Appendages.</p>
 */
public final class RoundLotFinraAdfQuoteMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 88;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Round Lot Finra Adf Quote Message";

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Denotes a particular condition applicable to the quote. Used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * Round Lot bid price. Implied 6 decimal places
     */
    private final RoundLotBidPriceField roundLotBidPrice = new RoundLotBidPriceField();

    /**
     * Round Lot bid size in shares
     */
    private final RoundLotBidSizeField roundLotBidSize = new RoundLotBidSizeField();

    /**
     * Round Lot offer price. Implied 6 decimal places
     */
    private final RoundLotOfferPriceField roundLotOfferPrice = new RoundLotOfferPriceField();

    /**
     * Round Lot offer size in shares
     */
    private final RoundLotOfferSizeField roundLotOfferSize = new RoundLotOfferSizeField();

    /**
     * Identifies Retail Price Improvement (RPI) interest priced better than the Protected BBO
     */
    private final RetailInterestIndicatorField retailInterestIndicator = new RetailInterestIndicatorField();

    /**
     * Identifies the settlement condition for a security
     */
    private final SettlementConditionField settlementCondition = new SettlementConditionField();

    /**
     * Identifies the market condition of a quote for a security (Normal, Crossed, or Locked)
     */
    private final MarketConditionField marketCondition = new MarketConditionField();

    /**
     * FINRA Market Maker ID of the quoting participant on FINRA's Alternative Display Facility, or the FINRA ADF Identifier FNRA. Left justified, space-filled
     */
    private final FinraMarketMakerIdField finraMarketMakerId = new FinraMarketMakerIdField();

    /**
     * FINRA ADF provided Quote Condition associated with the FINRA Best Bid Price. Space-filled when not applicable
     */
    private final FinraBestBidQuoteConditionField finraBestBidQuoteCondition = new FinraBestBidQuoteConditionField();

    /**
     * FINRA ADF provided Best Bid Price that is the FINRA Best Bid (FBBO). Implied 6 decimal places. Optional set to zero
     */
    private final FinraBestBidPriceField finraBestBidPrice = new FinraBestBidPriceField();

    /**
     * FINRA ADF provided Best Bid Size in shares. Optional set to zero
     */
    private final FinraBestBidSizeField finraBestBidSize = new FinraBestBidSizeField();

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Bid (FBBO). Left justified, space-filled
     */
    private final FinraBestBidMarketMakerIdField finraBestBidMarketMakerId = new FinraBestBidMarketMakerIdField();

    /**
     * FINRA ADF provided Quote Condition associated with the FINRA Best Offer Price. Space-filled when not applicable
     */
    private final FinraBestOfferQuoteConditionField finraBestOfferQuoteCondition = new FinraBestOfferQuoteConditionField();

    /**
     * FINRA ADF provided Best Offer Price that is the FINRA Best Offer (FBBO). Implied 6 decimal places. Optional set to zero
     */
    private final FinraBestOfferPriceField finraBestOfferPrice = new FinraBestOfferPriceField();

    /**
     * FINRA ADF provided Best Offer Size in shares. Optional set to zero
     */
    private final FinraBestOfferSizeField finraBestOfferSize = new FinraBestOfferSizeField();

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Offer (FBBO). Left justified, space-filled
     */
    private final FinraBestOfferMarketMakerIdField finraBestOfferMarketMakerId = new FinraBestOfferMarketMakerIdField();

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     */
    private final ClearPriorOddLotQuotesField clearPriorOddLotQuotes = new ClearPriorOddLotQuotesField();

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     */
    private final CountOfOddLotBidAppendagesField countOfOddLotBidAppendages = new CountOfOddLotBidAppendagesField();

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     */
    private final CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages = new CountOfOddLotOfferAppendagesField();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side, including FINRA Market Maker ID
     */
    private final OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage = new OddLotBidExtendedQuoteAppendageList();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
     */
    private final OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage = new OddLotOfferExtendedQuoteAppendageList();

    /**
     * Timestamp 2
     */
    private final Timestamp timestampField = new Timestamp();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securitySymbol), List.<Field>of(quoteCondition), List.<Field>of(roundLotBidPrice), List.<Field>of(roundLotBidSize), List.<Field>of(roundLotOfferPrice), List.<Field>of(roundLotOfferSize), List.<Field>of(retailInterestIndicator), List.<Field>of(settlementCondition), List.<Field>of(marketCondition), List.<Field>of(finraMarketMakerId), List.<Field>of(finraBestBidQuoteCondition), List.<Field>of(finraBestBidPrice), List.<Field>of(finraBestBidSize), List.<Field>of(finraBestBidMarketMakerId), List.<Field>of(finraBestOfferQuoteCondition), List.<Field>of(finraBestOfferPrice), List.<Field>of(finraBestOfferSize), List.<Field>of(finraBestOfferMarketMakerId), timestampField.fields(), List.<Field>of(clearPriorOddLotQuotes), List.<Field>of(countOfOddLotBidAppendages), List.<Field>of(countOfOddLotOfferAppendages)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Denotes a particular condition applicable to the quote. Used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * Round Lot bid price. Implied 6 decimal places
     *
     * @return the RoundLotBidPrice field
     */
    public RoundLotBidPriceField roundLotBidPrice() {
        return roundLotBidPrice;
    }

    /**
     * Round Lot bid size in shares
     *
     * @return the RoundLotBidSize field
     */
    public RoundLotBidSizeField roundLotBidSize() {
        return roundLotBidSize;
    }

    /**
     * Round Lot offer price. Implied 6 decimal places
     *
     * @return the RoundLotOfferPrice field
     */
    public RoundLotOfferPriceField roundLotOfferPrice() {
        return roundLotOfferPrice;
    }

    /**
     * Round Lot offer size in shares
     *
     * @return the RoundLotOfferSize field
     */
    public RoundLotOfferSizeField roundLotOfferSize() {
        return roundLotOfferSize;
    }

    /**
     * Identifies Retail Price Improvement (RPI) interest priced better than the Protected BBO
     *
     * @return the RetailInterestIndicator field
     */
    public RetailInterestIndicatorField retailInterestIndicator() {
        return retailInterestIndicator;
    }

    /**
     * Identifies the settlement condition for a security
     *
     * @return the SettlementCondition field
     */
    public SettlementConditionField settlementCondition() {
        return settlementCondition;
    }

    /**
     * Identifies the market condition of a quote for a security (Normal, Crossed, or Locked)
     *
     * @return the MarketCondition field
     */
    public MarketConditionField marketCondition() {
        return marketCondition;
    }

    /**
     * FINRA Market Maker ID of the quoting participant on FINRA's Alternative Display Facility, or the FINRA ADF Identifier FNRA. Left justified, space-filled
     *
     * @return the FinraMarketMakerId field
     */
    public FinraMarketMakerIdField finraMarketMakerId() {
        return finraMarketMakerId;
    }

    /**
     * FINRA ADF provided Quote Condition associated with the FINRA Best Bid Price. Space-filled when not applicable
     *
     * @return the FinraBestBidQuoteCondition field
     */
    public FinraBestBidQuoteConditionField finraBestBidQuoteCondition() {
        return finraBestBidQuoteCondition;
    }

    /**
     * FINRA ADF provided Best Bid Price that is the FINRA Best Bid (FBBO). Implied 6 decimal places. Optional set to zero
     *
     * @return the FinraBestBidPrice field
     */
    public FinraBestBidPriceField finraBestBidPrice() {
        return finraBestBidPrice;
    }

    /**
     * FINRA ADF provided Best Bid Size in shares. Optional set to zero
     *
     * @return the FinraBestBidSize field
     */
    public FinraBestBidSizeField finraBestBidSize() {
        return finraBestBidSize;
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Bid (FBBO). Left justified, space-filled
     *
     * @return the FinraBestBidMarketMakerId field
     */
    public FinraBestBidMarketMakerIdField finraBestBidMarketMakerId() {
        return finraBestBidMarketMakerId;
    }

    /**
     * FINRA ADF provided Quote Condition associated with the FINRA Best Offer Price. Space-filled when not applicable
     *
     * @return the FinraBestOfferQuoteCondition field
     */
    public FinraBestOfferQuoteConditionField finraBestOfferQuoteCondition() {
        return finraBestOfferQuoteCondition;
    }

    /**
     * FINRA ADF provided Best Offer Price that is the FINRA Best Offer (FBBO). Implied 6 decimal places. Optional set to zero
     *
     * @return the FinraBestOfferPrice field
     */
    public FinraBestOfferPriceField finraBestOfferPrice() {
        return finraBestOfferPrice;
    }

    /**
     * FINRA ADF provided Best Offer Size in shares. Optional set to zero
     *
     * @return the FinraBestOfferSize field
     */
    public FinraBestOfferSizeField finraBestOfferSize() {
        return finraBestOfferSize;
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Offer (FBBO). Left justified, space-filled
     *
     * @return the FinraBestOfferMarketMakerId field
     */
    public FinraBestOfferMarketMakerIdField finraBestOfferMarketMakerId() {
        return finraBestOfferMarketMakerId;
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the ClearPriorOddLotQuotes field
     */
    public ClearPriorOddLotQuotesField clearPriorOddLotQuotes() {
        return clearPriorOddLotQuotes;
    }

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     *
     * @return the CountOfOddLotBidAppendages field
     */
    public CountOfOddLotBidAppendagesField countOfOddLotBidAppendages() {
        return countOfOddLotBidAppendages;
    }

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     *
     * @return the CountOfOddLotOfferAppendages field
     */
    public CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages() {
        return countOfOddLotOfferAppendages;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side, including FINRA Market Maker ID
     *
     * <p>Encode writes this list's size to the CountOfOddLotBidAppendages field.</p>
     *
     * @return the OddLotBidExtendedQuoteAppendage entries
     */
    public OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage() {
        return oddLotBidExtendedQuoteAppendage;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
     *
     * <p>Encode writes this list's size to the CountOfOddLotOfferAppendages field.</p>
     *
     * @return the OddLotOfferExtendedQuoteAppendage entries
     */
    public OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage() {
        return oddLotOfferExtendedQuoteAppendage;
    }

    /**
     * Timestamp 2
     *
     * @return the Timestamp record
     */
    public Timestamp timestampField() {
        return timestampField;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidExtendedQuoteAppendage.byteLength() + oddLotOfferExtendedQuoteAppendage.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!roundLotBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidPriceField.BYTE_LENGTH;
        if (!roundLotBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidSizeField.BYTE_LENGTH;
        if (!roundLotOfferPrice.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferPriceField.BYTE_LENGTH;
        if (!roundLotOfferSize.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferSizeField.BYTE_LENGTH;
        if (!retailInterestIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RetailInterestIndicatorField.BYTE_LENGTH;
        if (!settlementCondition.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementConditionField.BYTE_LENGTH;
        if (!marketCondition.parse(data, cursor)) {
            return false;
        }
        cursor += MarketConditionField.BYTE_LENGTH;
        if (!finraMarketMakerId.parse(data, cursor)) {
            return false;
        }
        cursor += FinraMarketMakerIdField.BYTE_LENGTH;
        if (!finraBestBidQuoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestBidQuoteConditionField.BYTE_LENGTH;
        if (!finraBestBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestBidPriceField.BYTE_LENGTH;
        if (!finraBestBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestBidSizeField.BYTE_LENGTH;
        if (!finraBestBidMarketMakerId.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestBidMarketMakerIdField.BYTE_LENGTH;
        if (!finraBestOfferQuoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestOfferQuoteConditionField.BYTE_LENGTH;
        if (!finraBestOfferPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestOfferPriceField.BYTE_LENGTH;
        if (!finraBestOfferSize.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestOfferSizeField.BYTE_LENGTH;
        if (!finraBestOfferMarketMakerId.parse(data, cursor)) {
            return false;
        }
        cursor += FinraBestOfferMarketMakerIdField.BYTE_LENGTH;
        if (!timestampField.parseFrom(data, cursor, end - 3)) {
            return false;
        }
        cursor += timestampField.byteLength();
        if (!clearPriorOddLotQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += ClearPriorOddLotQuotesField.BYTE_LENGTH;
        if (!countOfOddLotBidAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotBidAppendagesField.BYTE_LENGTH;
        if (!countOfOddLotOfferAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotOfferAppendagesField.BYTE_LENGTH;
        if (!oddLotBidExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotBidAppendages.value())) {
            return false;
        }
        cursor += oddLotBidExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotOfferAppendages.value())) {
            return false;
        }
        cursor += oddLotOfferExtendedQuoteAppendage.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotBidExtendedQuoteAppendage holds " + oddLotBidExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        if (oddLotOfferExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotOfferExtendedQuoteAppendage holds " + oddLotOfferExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        countOfOddLotBidAppendages.value((short) oddLotBidExtendedQuoteAppendage.size());
        countOfOddLotOfferAppendages.value((short) oddLotOfferExtendedQuoteAppendage.size());
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = roundLotBidPrice.encode(data, cursor);
        cursor = roundLotBidSize.encode(data, cursor);
        cursor = roundLotOfferPrice.encode(data, cursor);
        cursor = roundLotOfferSize.encode(data, cursor);
        cursor = retailInterestIndicator.encode(data, cursor);
        cursor = settlementCondition.encode(data, cursor);
        cursor = marketCondition.encode(data, cursor);
        cursor = finraMarketMakerId.encode(data, cursor);
        cursor = finraBestBidQuoteCondition.encode(data, cursor);
        cursor = finraBestBidPrice.encode(data, cursor);
        cursor = finraBestBidSize.encode(data, cursor);
        cursor = finraBestBidMarketMakerId.encode(data, cursor);
        cursor = finraBestOfferQuoteCondition.encode(data, cursor);
        cursor = finraBestOfferPrice.encode(data, cursor);
        cursor = finraBestOfferSize.encode(data, cursor);
        cursor = finraBestOfferMarketMakerId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = clearPriorOddLotQuotes.encode(data, cursor);
        cursor = countOfOddLotBidAppendages.encode(data, cursor);
        cursor = countOfOddLotOfferAppendages.encode(data, cursor);
        cursor = oddLotBidExtendedQuoteAppendage.encode(data, cursor);
        cursor = oddLotOfferExtendedQuoteAppendage.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        timestampField.clear();
        oddLotBidExtendedQuoteAppendage.clear();
        oddLotOfferExtendedQuoteAppendage.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isRecognized()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        return oddLotOfferExtendedQuoteAppendage.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isValid()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!securitySymbol.isDecoded()) {
            return Optional.of(securitySymbol);
        }
        if (!quoteCondition.isDecoded()) {
            return Optional.of(quoteCondition);
        }
        if (!roundLotBidPrice.isDecoded()) {
            return Optional.of(roundLotBidPrice);
        }
        if (!roundLotBidSize.isDecoded()) {
            return Optional.of(roundLotBidSize);
        }
        if (!roundLotOfferPrice.isDecoded()) {
            return Optional.of(roundLotOfferPrice);
        }
        if (!roundLotOfferSize.isDecoded()) {
            return Optional.of(roundLotOfferSize);
        }
        if (!retailInterestIndicator.isDecoded()) {
            return Optional.of(retailInterestIndicator);
        }
        if (!settlementCondition.isDecoded()) {
            return Optional.of(settlementCondition);
        }
        if (!marketCondition.isDecoded()) {
            return Optional.of(marketCondition);
        }
        if (!finraMarketMakerId.isDecoded()) {
            return Optional.of(finraMarketMakerId);
        }
        if (!finraBestBidQuoteCondition.isDecoded()) {
            return Optional.of(finraBestBidQuoteCondition);
        }
        if (!finraBestBidPrice.isDecoded()) {
            return Optional.of(finraBestBidPrice);
        }
        if (!finraBestBidSize.isDecoded()) {
            return Optional.of(finraBestBidSize);
        }
        if (!finraBestBidMarketMakerId.isDecoded()) {
            return Optional.of(finraBestBidMarketMakerId);
        }
        if (!finraBestOfferQuoteCondition.isDecoded()) {
            return Optional.of(finraBestOfferQuoteCondition);
        }
        if (!finraBestOfferPrice.isDecoded()) {
            return Optional.of(finraBestOfferPrice);
        }
        if (!finraBestOfferSize.isDecoded()) {
            return Optional.of(finraBestOfferSize);
        }
        if (!finraBestOfferMarketMakerId.isDecoded()) {
            return Optional.of(finraBestOfferMarketMakerId);
        }
        if (!timestampField.isDecoded()) {
            return timestampField.failedAt();
        }
        if (!clearPriorOddLotQuotes.isDecoded()) {
            return Optional.of(clearPriorOddLotQuotes);
        }
        if (!countOfOddLotBidAppendages.isDecoded()) {
            return Optional.of(countOfOddLotBidAppendages);
        }
        if (!countOfOddLotOfferAppendages.isDecoded()) {
            return Optional.of(countOfOddLotOfferAppendages);
        }
        if (!oddLotBidExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotBidExtendedQuoteAppendage.failedEntry().flatMap(OddLotBidExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotBidAppendages));
        }
        if (!oddLotOfferExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotOfferExtendedQuoteAppendage.failedEntry().flatMap(OddLotOfferExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotOfferAppendages));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "RoundLotBidPrice" -> Optional.of(roundLotBidPrice);
            case "RoundLotBidSize" -> Optional.of(roundLotBidSize);
            case "RoundLotOfferPrice" -> Optional.of(roundLotOfferPrice);
            case "RoundLotOfferSize" -> Optional.of(roundLotOfferSize);
            case "RetailInterestIndicator" -> Optional.of(retailInterestIndicator);
            case "SettlementCondition" -> Optional.of(settlementCondition);
            case "MarketCondition" -> Optional.of(marketCondition);
            case "FinraMarketMakerId" -> Optional.of(finraMarketMakerId);
            case "FinraBestBidQuoteCondition" -> Optional.of(finraBestBidQuoteCondition);
            case "FinraBestBidPrice" -> Optional.of(finraBestBidPrice);
            case "FinraBestBidSize" -> Optional.of(finraBestBidSize);
            case "FinraBestBidMarketMakerId" -> Optional.of(finraBestBidMarketMakerId);
            case "FinraBestOfferQuoteCondition" -> Optional.of(finraBestOfferQuoteCondition);
            case "FinraBestOfferPrice" -> Optional.of(finraBestOfferPrice);
            case "FinraBestOfferSize" -> Optional.of(finraBestOfferSize);
            case "FinraBestOfferMarketMakerId" -> Optional.of(finraBestOfferMarketMakerId);
            case "ClearPriorOddLotQuotes" -> Optional.of(clearPriorOddLotQuotes);
            case "CountOfOddLotBidAppendages" -> Optional.of(countOfOddLotBidAppendages);
            case "CountOfOddLotOfferAppendages" -> Optional.of(countOfOddLotOfferAppendages);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RoundLotFinraAdfQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidExtendedQuoteAppendage.diffFields(message.oddLotBidExtendedQuoteAppendage));
        changed.addAll(oddLotOfferExtendedQuoteAppendage.diffFields(message.oddLotOfferExtendedQuoteAppendage));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            oddLotBidExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(", ");
            oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        oddLotBidExtendedQuoteAppendage.toFormattedString(builder, nested);
        oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoundLotFinraAdfQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidExtendedQuoteAppendage.equals(message.oddLotBidExtendedQuoteAppendage) && oddLotOfferExtendedQuoteAppendage.equals(message.oddLotOfferExtendedQuoteAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidExtendedQuoteAppendage, oddLotOfferExtendedQuoteAppendage);
    }
}
