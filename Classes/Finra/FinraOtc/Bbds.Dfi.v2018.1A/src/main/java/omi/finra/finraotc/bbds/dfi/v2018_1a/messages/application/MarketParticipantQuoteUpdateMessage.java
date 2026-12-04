package omi.finra.finraotc.bbds.dfi.v2018_1a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.AskPriceDenominatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.AskPriceField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.AskSizeField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.BidPriceDenominatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.BidPriceField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.BidSizeField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.CurrencyField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideAppendageIndicatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MarketParticipantIdentifierField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MarketParticipantLocationIdField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MarketParticipantQuoteConditionField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.MarketParticipantStatusField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.OtcbbSymbolField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.OtcbbTypeField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.UnsolicitedIndicatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.WantedIndicatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.structs.InsideAppendage;
import omi.finra.finraotc.bbds.dfi.v2018_1a.structs.MessageHeader;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.Field;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.Message;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.PrintOptions;

/**
 * Represents the MarketParticipantQuoteUpdateMessage message from the Bbds protocol.
 *
 * <p>The following message format will be used to disseminate the best-priced quotation for all OTCBB quoting participants and the Inside Quote in each issue</p>
 */
public final class MarketParticipantQuoteUpdateMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '1';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 83;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Participant Quote Update Message";

    /**
     * This alphanumeric field indicates the issue symbol for the OTCBB security being quoted
     */
    private final OtcbbSymbolField otcbbSymbol = new OtcbbSymbolField();

    /**
     * This alphanumeric field indicates if the OTCBB issue being quoted is eligible for real-time or indicative updates
     */
    private final OtcbbTypeField otcbbType = new OtcbbTypeField();

    /**
     * The Market Participant Identifier (MPID) field indicates the identifier assigned by FINRA to the OTCBB Market Participant that is responsible for generating a quotation message
     */
    private final MarketParticipantIdentifierField marketParticipantIdentifier = new MarketParticipantIdentifierField();

    /**
     * The Market Participant Location ID field identifies the branch or trading desk at Market Maker firm or ECN responsible for entering and maintaining quote in the give OTCBB issue
     */
    private final MarketParticipantLocationIdField marketParticipantLocationId = new MarketParticipantLocationIdField();

    /**
     * This alphanumeric field indicates the current status for the Market Participant position for the issue
     */
    private final MarketParticipantStatusField marketParticipantStatus = new MarketParticipantStatusField();

    /**
     * The Market Participant Quote Condition field indicates the current quotation state for a Market Participant in a given OTCBB issue
     */
    private final MarketParticipantQuoteConditionField marketParticipantQuoteCondition = new MarketParticipantQuoteConditionField();

    /**
     * The Offer Wanted/Bid Wanted Indicator field indicates a special, unpriced OTCBB quotation from a market participant
     */
    private final WantedIndicatorField wantedIndicator = new WantedIndicatorField();

    /**
     * The Unsolicited Indicator field indicates if the Market Participant is entering an unsolicited quote in a given security
     */
    private final UnsolicitedIndicatorField unsolicitedIndicator = new UnsolicitedIndicatorField();

    /**
     * The Bid Price Denominator field denotes the whole dollar and decimal digit composition of the Bid Price field
     */
    private final BidPriceDenominatorField bidPriceDenominator = new BidPriceDenominatorField();

    /**
     * The Bid Price is the price at which the OTCBB quoting participant is willing to buy the security for at a given time
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * The Bid Size represents the amount of shares available at the quoting participant’s Bid Price in the given security
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * The Ask Price Denominator denotes the whole dollar and decimal digit composition of the Ask Price field
     */
    private final AskPriceDenominatorField askPriceDenominator = new AskPriceDenominatorField();

    /**
     * The Ask price is the price at which the quoting participant is willing to sell (offer) the security for at any given time
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * The Ask Size represents the amount of shares available at the quoting participant’s Ask Price in the given security
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * This field indicates the currency in which the trade transaction was reported
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * The Inside Appendage Indicator field indicates how the Inside quote for the OTCBB issue is impacted by the current Market Participant update
     */
    private final InsideAppendageIndicatorField insideAppendageIndicator = new InsideAppendageIndicatorField();

    /**
     * Message Header
     */
    private final MessageHeader messageHeader = new MessageHeader();

    /**
     * Inside Appendage
     */
    private final InsideAppendage insideAppendage = new InsideAppendage();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(messageHeader.fields(), List.<Field>of(otcbbSymbol), List.<Field>of(otcbbType), List.<Field>of(marketParticipantIdentifier), List.<Field>of(marketParticipantLocationId), List.<Field>of(marketParticipantStatus), List.<Field>of(marketParticipantQuoteCondition), List.<Field>of(wantedIndicator), List.<Field>of(unsolicitedIndicator), List.<Field>of(bidPriceDenominator), List.<Field>of(bidPrice), List.<Field>of(bidSize), List.<Field>of(askPriceDenominator), List.<Field>of(askPrice), List.<Field>of(askSize), List.<Field>of(currency), List.<Field>of(insideAppendageIndicator)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * This alphanumeric field indicates the issue symbol for the OTCBB security being quoted
     *
     * @return the OtcbbSymbol field
     */
    public OtcbbSymbolField otcbbSymbol() {
        return otcbbSymbol;
    }

    /**
     * This alphanumeric field indicates if the OTCBB issue being quoted is eligible for real-time or indicative updates
     *
     * @return the OtcbbType field
     */
    public OtcbbTypeField otcbbType() {
        return otcbbType;
    }

    /**
     * The Market Participant Identifier (MPID) field indicates the identifier assigned by FINRA to the OTCBB Market Participant that is responsible for generating a quotation message
     *
     * @return the MarketParticipantIdentifier field
     */
    public MarketParticipantIdentifierField marketParticipantIdentifier() {
        return marketParticipantIdentifier;
    }

    /**
     * The Market Participant Location ID field identifies the branch or trading desk at Market Maker firm or ECN responsible for entering and maintaining quote in the give OTCBB issue
     *
     * @return the MarketParticipantLocationId field
     */
    public MarketParticipantLocationIdField marketParticipantLocationId() {
        return marketParticipantLocationId;
    }

    /**
     * This alphanumeric field indicates the current status for the Market Participant position for the issue
     *
     * @return the MarketParticipantStatus field
     */
    public MarketParticipantStatusField marketParticipantStatus() {
        return marketParticipantStatus;
    }

    /**
     * The Market Participant Quote Condition field indicates the current quotation state for a Market Participant in a given OTCBB issue
     *
     * @return the MarketParticipantQuoteCondition field
     */
    public MarketParticipantQuoteConditionField marketParticipantQuoteCondition() {
        return marketParticipantQuoteCondition;
    }

    /**
     * The Offer Wanted/Bid Wanted Indicator field indicates a special, unpriced OTCBB quotation from a market participant
     *
     * @return the WantedIndicator field
     */
    public WantedIndicatorField wantedIndicator() {
        return wantedIndicator;
    }

    /**
     * The Unsolicited Indicator field indicates if the Market Participant is entering an unsolicited quote in a given security
     *
     * @return the UnsolicitedIndicator field
     */
    public UnsolicitedIndicatorField unsolicitedIndicator() {
        return unsolicitedIndicator;
    }

    /**
     * The Bid Price Denominator field denotes the whole dollar and decimal digit composition of the Bid Price field
     *
     * @return the BidPriceDenominator field
     */
    public BidPriceDenominatorField bidPriceDenominator() {
        return bidPriceDenominator;
    }

    /**
     * The Bid Price is the price at which the OTCBB quoting participant is willing to buy the security for at a given time
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * The Bid Size represents the amount of shares available at the quoting participant’s Bid Price in the given security
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * The Ask Price Denominator denotes the whole dollar and decimal digit composition of the Ask Price field
     *
     * @return the AskPriceDenominator field
     */
    public AskPriceDenominatorField askPriceDenominator() {
        return askPriceDenominator;
    }

    /**
     * The Ask price is the price at which the quoting participant is willing to sell (offer) the security for at any given time
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * The Ask Size represents the amount of shares available at the quoting participant’s Ask Price in the given security
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * This field indicates the currency in which the trade transaction was reported
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * The Inside Appendage Indicator field indicates how the Inside quote for the OTCBB issue is impacted by the current Market Participant update
     *
     * @return the InsideAppendageIndicator field
     */
    public InsideAppendageIndicatorField insideAppendageIndicator() {
        return insideAppendageIndicator;
    }

    /**
     * Message Header
     *
     * @return the MessageHeader record
     */
    public MessageHeader messageHeader() {
        return messageHeader;
    }

    /**
     * Inside Appendage
     *
     * @return the InsideAppendage record
     */
    public InsideAppendage insideAppendage() {
        return insideAppendage;
    }

    /**
     * Returns whether the fields before the InsideAppendage put it on the wire.
     *
     * <p>Decode reads the InsideAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the InsideAppendage is on the wire
     */
    public boolean insideAppendagePresent() {
        return insideAppendageIndicator.rawValue() == '3';
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (insideAppendagePresent() ? insideAppendage.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        for (int[] run = MessageHeader.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += MessageHeader.BYTE_LENGTH;
        cursor += 11;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        runs.add(cursor).add(1);
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 12;
        cursor += 7;
        cursor += 1;
        cursor += 12;
        cursor += 7;
        cursor += 3;
        cursor += 1;
        if (insideAppendagePresent()) {
            for (int[] run = InsideAppendage.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
                runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
            }
            cursor += InsideAppendage.BYTE_LENGTH;
        }
        return cursor;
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
        if (!messageHeader.parseFrom(data, cursor, end - 63)) {
            return false;
        }
        cursor += messageHeader.byteLength();
        if (!otcbbSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += OtcbbSymbolField.BYTE_LENGTH;
        if (!otcbbType.parse(data, cursor)) {
            return false;
        }
        cursor += OtcbbTypeField.BYTE_LENGTH;
        if (!marketParticipantIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantIdentifierField.BYTE_LENGTH;
        if (!marketParticipantLocationId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantLocationIdField.BYTE_LENGTH;
        if (!marketParticipantStatus.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantStatusField.BYTE_LENGTH;
        if (!marketParticipantQuoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantQuoteConditionField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!wantedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += WantedIndicatorField.BYTE_LENGTH;
        if (!unsolicitedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += UnsolicitedIndicatorField.BYTE_LENGTH;
        if (!bidPriceDenominator.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceDenominatorField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!askPriceDenominator.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceDenominatorField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!insideAppendageIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += InsideAppendageIndicatorField.BYTE_LENGTH;
        if (insideAppendagePresent()) {
            if (!insideAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += insideAppendage.byteLength();
        }

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = messageHeader.encode(data, cursor);
        cursor = otcbbSymbol.encode(data, cursor);
        cursor = otcbbType.encode(data, cursor);
        cursor = marketParticipantIdentifier.encode(data, cursor);
        cursor = marketParticipantLocationId.encode(data, cursor);
        cursor = marketParticipantStatus.encode(data, cursor);
        cursor = marketParticipantQuoteCondition.encode(data, cursor);
        if (buffer != null && buffer.length >= 37) {
            System.arraycopy(buffer, 36, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = wantedIndicator.encode(data, cursor);
        cursor = unsolicitedIndicator.encode(data, cursor);
        cursor = bidPriceDenominator.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = askPriceDenominator.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = insideAppendageIndicator.encode(data, cursor);
        if (insideAppendagePresent()) {
            cursor = insideAppendage.encode(data, cursor);
        }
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
        messageHeader.clear();
        insideAppendage.clear();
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
        return !insideAppendagePresent() || insideAppendage.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (insideAppendagePresent() && !insideAppendage.isValid()) {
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
            case "OtcbbSymbol" -> Optional.of(otcbbSymbol);
            case "OtcbbType" -> Optional.of(otcbbType);
            case "MarketParticipantIdentifier" -> Optional.of(marketParticipantIdentifier);
            case "MarketParticipantLocationId" -> Optional.of(marketParticipantLocationId);
            case "MarketParticipantStatus" -> Optional.of(marketParticipantStatus);
            case "MarketParticipantQuoteCondition" -> Optional.of(marketParticipantQuoteCondition);
            case "WantedIndicator" -> Optional.of(wantedIndicator);
            case "UnsolicitedIndicator" -> Optional.of(unsolicitedIndicator);
            case "BidPriceDenominator" -> Optional.of(bidPriceDenominator);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "AskPriceDenominator" -> Optional.of(askPriceDenominator);
            case "AskPrice" -> Optional.of(askPrice);
            case "AskSize" -> Optional.of(askSize);
            case "Currency" -> Optional.of(currency);
            case "InsideAppendageIndicator" -> Optional.of(insideAppendageIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketParticipantQuoteUpdateMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(insideAppendage.diffFields(message.insideAppendage));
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
            if (insideAppendagePresent()) {
                builder.append(", ");
                insideAppendage.toFormattedString(builder, options);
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
        if (insideAppendagePresent()) {
            insideAppendage.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketParticipantQuoteUpdateMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && insideAppendage.equals(message.insideAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, insideAppendage);
    }
}
