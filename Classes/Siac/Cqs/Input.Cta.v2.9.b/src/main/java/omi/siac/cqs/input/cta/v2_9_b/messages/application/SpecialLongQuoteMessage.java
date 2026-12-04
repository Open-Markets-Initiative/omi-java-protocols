package omi.siac.cqs.input.cta.v2_9_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cqs.input.cta.v2_9_b.fields.BidPriceField;
import omi.siac.cqs.input.cta.v2_9_b.fields.BidSizeField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestBidMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestBidPriceField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestBidQuoteConditionField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestBidSizeField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestOfferMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestOfferPriceField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestOfferQuoteConditionField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraBestOfferSizeField;
import omi.siac.cqs.input.cta.v2_9_b.fields.FinraMarketMakerIdField;
import omi.siac.cqs.input.cta.v2_9_b.fields.InstrumentTypeField;
import omi.siac.cqs.input.cta.v2_9_b.fields.MarketConditionField;
import omi.siac.cqs.input.cta.v2_9_b.fields.OfferPriceField;
import omi.siac.cqs.input.cta.v2_9_b.fields.OfferSizeField;
import omi.siac.cqs.input.cta.v2_9_b.fields.QuoteConditionField;
import omi.siac.cqs.input.cta.v2_9_b.fields.RetailInterestIndicatorField;
import omi.siac.cqs.input.cta.v2_9_b.fields.SecurityStatusIndicatorField;
import omi.siac.cqs.input.cta.v2_9_b.fields.SecuritySymbolField;
import omi.siac.cqs.input.cta.v2_9_b.fields.SettlementConditionField;
import omi.siac.cqs.input.cta.v2_9_b.fields.ShortSaleRestrictionIndicatorField;
import omi.siac.cqs.input.cta.v2_9_b.structs.Timestamp;
import omi.siac.cqs.input.cta.v2_9_b.types.Field;
import omi.siac.cqs.input.cta.v2_9_b.types.Message;
import omi.siac.cqs.input.cta.v2_9_b.types.PrintOptions;

/**
 * Represents the SpecialLongQuoteMessage message from the Input protocol.
 *
 * <p>Used only by FINRA ADF for CTA eligible Equity, Local Issue or Bond to identify the FINRA Best Bid and Best Offer at the Bid and/or Offer side. Will be discontinued in favor of Round Lot FINRA ADF Quote.</p>
 */
public final class SpecialLongQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Special Long Quote Message";

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies the instrument type relevant to the quote
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Denotes a particular condition applicable to the quote. Used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * Security Status Indicator codes in input Quote messages are not supported by CQS. Must be Space
     */
    private final SecurityStatusIndicatorField securityStatusIndicator = new SecurityStatusIndicatorField();

    /**
     * Bid price. Implied 6 decimal places
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * Bid size in shares
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * Offer price. Implied 6 decimal places
     */
    private final OfferPriceField offerPrice = new OfferPriceField();

    /**
     * Offer size in shares
     */
    private final OfferSizeField offerSize = new OfferSizeField();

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
     * Identifies whether or not a Short Sale Restriction is in effect
     */
    private final ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator = new ShortSaleRestrictionIndicatorField();

    /**
     * Timestamp 2
     */
    private final Timestamp timestampField = new Timestamp();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securitySymbol), List.<Field>of(instrumentType), List.<Field>of(quoteCondition), List.<Field>of(securityStatusIndicator), List.<Field>of(bidPrice), List.<Field>of(bidSize), List.<Field>of(offerPrice), List.<Field>of(offerSize), List.<Field>of(retailInterestIndicator), List.<Field>of(settlementCondition), List.<Field>of(marketCondition), List.<Field>of(finraMarketMakerId), List.<Field>of(finraBestBidQuoteCondition), List.<Field>of(finraBestBidPrice), List.<Field>of(finraBestBidSize), List.<Field>of(finraBestBidMarketMakerId), List.<Field>of(finraBestOfferQuoteCondition), List.<Field>of(finraBestOfferPrice), List.<Field>of(finraBestOfferSize), List.<Field>of(finraBestOfferMarketMakerId), timestampField.fields(), List.<Field>of(shortSaleRestrictionIndicator)).flatMap(List::stream).toList();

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
     * Identifies the instrument type relevant to the quote
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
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
     * Security Status Indicator codes in input Quote messages are not supported by CQS. Must be Space
     *
     * @return the SecurityStatusIndicator field
     */
    public SecurityStatusIndicatorField securityStatusIndicator() {
        return securityStatusIndicator;
    }

    /**
     * Bid price. Implied 6 decimal places
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * Bid size in shares
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * Offer price. Implied 6 decimal places
     *
     * @return the OfferPrice field
     */
    public OfferPriceField offerPrice() {
        return offerPrice;
    }

    /**
     * Offer size in shares
     *
     * @return the OfferSize field
     */
    public OfferSizeField offerSize() {
        return offerSize;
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
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the ShortSaleRestrictionIndicator field
     */
    public ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator() {
        return shortSaleRestrictionIndicator;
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
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!instrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!securityStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityStatusIndicatorField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!offerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OfferPriceField.BYTE_LENGTH;
        if (!offerSize.parse(data, cursor)) {
            return false;
        }
        cursor += OfferSizeField.BYTE_LENGTH;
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
        if (!timestampField.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += timestampField.byteLength();
        return shortSaleRestrictionIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = securityStatusIndicator.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = offerPrice.encode(data, cursor);
        cursor = offerSize.encode(data, cursor);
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
        cursor = shortSaleRestrictionIndicator.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        timestampField.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "InstrumentType" -> Optional.of(instrumentType);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "SecurityStatusIndicator" -> Optional.of(securityStatusIndicator);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "OfferPrice" -> Optional.of(offerPrice);
            case "OfferSize" -> Optional.of(offerSize);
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
            case "ShortSaleRestrictionIndicator" -> Optional.of(shortSaleRestrictionIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SpecialLongQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof SpecialLongQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
