package omi.gpw.bondspot.quotes.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.AskPriceField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.AskSizeField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.BidPriceField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.BidSizeField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.NumberAskOrdersField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.NumberBidOrdersField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.PriceScaleCodeField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.QuoteConditionField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.QuoteLinkIdField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.QuoteNumberField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.TypeOfAskPriceField;
import omi.gpw.bondspot.quotes.xdp.v6_8.fields.TypeOfBidPriceField;
import omi.gpw.bondspot.quotes.xdp.v6_8.types.Field;
import omi.gpw.bondspot.quotes.xdp.v6_8.types.Message;
import omi.gpw.bondspot.quotes.xdp.v6_8.types.PrintOptions;

/**
 * Represents the QuotesAndBbo5Message message from the Quotes protocol.
 *
 * <p>A Quotes &amp; BBO5 message indicates the modification of one or more of the N best limits (N being the number of limits disseminated for the given exchange 1 ) for an instrument and, during the Pre-Opening phase, the modification of the "market summary" for the instrument</p>
 */
public final class QuotesAndBbo5Message implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quotes And Bbo 5 Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 47, 1 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * Not used
     */
    private final QuoteLinkIdField quoteLinkId = new QuoteLinkIdField();

    /**
     * Ask Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     */
    private final AskPriceField askPrice = new AskPriceField();

    /**
     * Total number of shares requested in sell orders at the ask price
     */
    private final AskSizeField askSize = new AskSizeField();

    /**
     * Bid Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     */
    private final BidPriceField bidPrice = new BidPriceField();

    /**
     * Total number of securities requested in buy orders at the bid price
     */
    private final BidSizeField bidSize = new BidSizeField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of sell orders at the ask price
     */
    private final NumberAskOrdersField numberAskOrders = new NumberAskOrdersField();

    /**
     * Number of buy orders at the bid price Set to 1 when QuoteNumber is equal to 0 (Market Summary)
     */
    private final NumberBidOrdersField numberBidOrders = new NumberBidOrdersField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Type Of Ask Price
     */
    private final TypeOfAskPriceField typeOfAskPrice = new TypeOfAskPriceField();

    /**
     * Type Of Bid Price
     */
    private final TypeOfBidPriceField typeOfBidPrice = new TypeOfBidPriceField();

    /**
     * Liquidity provider presence indicator, only provided for instruments traded on a LP quote driven book
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * Indicates the level in the order book for the given aggregate quote, derived from it's price value
     */
    private final QuoteNumberField quoteNumber = new QuoteNumberField();

    /**
     * Applicable to all prices in the message
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceSeqNum, sourceTime, quoteLinkId, askPrice, askSize, bidPrice, bidSize, systemId, numberAskOrders, numberBidOrders, sourceTimeMicroSecs, typeOfAskPrice, typeOfBidPrice, quoteCondition, quoteNumber, priceScaleCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * Not used
     *
     * @return the QuoteLinkId field
     */
    public QuoteLinkIdField quoteLinkId() {
        return quoteLinkId;
    }

    /**
     * Ask Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     *
     * @return the AskPrice field
     */
    public AskPriceField askPrice() {
        return askPrice;
    }

    /**
     * Total number of shares requested in sell orders at the ask price
     *
     * @return the AskSize field
     */
    public AskSizeField askSize() {
        return askSize;
    }

    /**
     * Bid Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     *
     * @return the BidPrice field
     */
    public BidPriceField bidPrice() {
        return bidPrice;
    }

    /**
     * Total number of securities requested in buy orders at the bid price
     *
     * @return the BidSize field
     */
    public BidSizeField bidSize() {
        return bidSize;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of sell orders at the ask price
     *
     * @return the NumberAskOrders field
     */
    public NumberAskOrdersField numberAskOrders() {
        return numberAskOrders;
    }

    /**
     * Number of buy orders at the bid price Set to 1 when QuoteNumber is equal to 0 (Market Summary)
     *
     * @return the NumberBidOrders field
     */
    public NumberBidOrdersField numberBidOrders() {
        return numberBidOrders;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Type Of Ask Price
     *
     * @return the TypeOfAskPrice field
     */
    public TypeOfAskPriceField typeOfAskPrice() {
        return typeOfAskPrice;
    }

    /**
     * Type Of Bid Price
     *
     * @return the TypeOfBidPrice field
     */
    public TypeOfBidPriceField typeOfBidPrice() {
        return typeOfBidPrice;
    }

    /**
     * Liquidity provider presence indicator, only provided for instruments traded on a LP quote driven book
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * Indicates the level in the order book for the given aggregate quote, derived from it's price value
     *
     * @return the QuoteNumber field
     */
    public QuoteNumberField quoteNumber() {
        return quoteNumber;
    }

    /**
     * Applicable to all prices in the message
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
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
        return PADDING.clone();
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!quoteLinkId.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteLinkIdField.BYTE_LENGTH;
        if (!askPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceField.BYTE_LENGTH;
        if (!askSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeField.BYTE_LENGTH;
        if (!bidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceField.BYTE_LENGTH;
        if (!bidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!numberAskOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NumberAskOrdersField.BYTE_LENGTH;
        if (!numberBidOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NumberBidOrdersField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!typeOfAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfAskPriceField.BYTE_LENGTH;
        if (!typeOfBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfBidPriceField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!quoteNumber.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteNumberField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = quoteLinkId.encode(data, cursor);
        cursor = askPrice.encode(data, cursor);
        cursor = askSize.encode(data, cursor);
        cursor = bidPrice.encode(data, cursor);
        cursor = bidSize.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = numberAskOrders.encode(data, cursor);
        cursor = numberBidOrders.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = typeOfAskPrice.encode(data, cursor);
        cursor = typeOfBidPrice.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = quoteNumber.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 48) {
            System.arraycopy(buffer, 47, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "QuoteLinkId" -> Optional.of(quoteLinkId);
            case "AskPrice" -> Optional.of(askPrice);
            case "AskSize" -> Optional.of(askSize);
            case "BidPrice" -> Optional.of(bidPrice);
            case "BidSize" -> Optional.of(bidSize);
            case "SystemId" -> Optional.of(systemId);
            case "NumberAskOrders" -> Optional.of(numberAskOrders);
            case "NumberBidOrders" -> Optional.of(numberBidOrders);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "TypeOfAskPrice" -> Optional.of(typeOfAskPrice);
            case "TypeOfBidPrice" -> Optional.of(typeOfBidPrice);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "QuoteNumber" -> Optional.of(quoteNumber);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuotesAndBbo5Message message)) {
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
        if (!(other instanceof QuotesAndBbo5Message message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
