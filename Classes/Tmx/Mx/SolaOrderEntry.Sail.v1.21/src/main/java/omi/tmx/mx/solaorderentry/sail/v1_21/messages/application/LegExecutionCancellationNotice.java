package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.IdCodeForTheCounterpartParticipantField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.LegNumberField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.OriginalReferenceIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.PriceTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityTradedField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.ReferenceIdOrderIdOrQuoteIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.SpecialTradeIndicatorField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyGroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyInstrumentIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyTradeNumberField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StrategyVerbSideField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradeMemoField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradeNumberField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradePriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradeTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TraderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TradingEngineTimestampOfTheTradeLocalHhmmssField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.VerbSideField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.ClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the LegExecutionCancellationNotice message from the SolaOrderEntry protocol.
 *
 * <p>This message is sent by the Exchange to report the execution of a cancellation by the MOD for a leg of the strategy trade. This message has the same number of bytes and format as the NL: Leg Execution Notice message.</p>
 */
public final class LegExecutionCancellationNotice implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 235;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Leg Execution Cancellation Notice";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 84, 5, 142, 6 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final ReferenceIdOrderIdOrQuoteIdField referenceIdOrderIdOrQuoteId = new ReferenceIdOrderIdOrQuoteIdField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * Number of contracts or shares
     */
    private final QuantityTradedField quantityTraded = new QuantityTradedField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     */
    private final TradingEngineTimestampOfTheTradeLocalHhmmssField tradingEngineTimestampOfTheTradeLocalHhmmss = new TradingEngineTimestampOfTheTradeLocalHhmmssField();

    /**
     * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
     */
    private final SpecialTradeIndicatorField specialTradeIndicator = new SpecialTradeIndicatorField();

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     */
    private final PriceTypeField priceType = new PriceTypeField();

    /**
     * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Identifies the trade number for an Instrument and one day
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Text entered by the MOD when it is a manual trade entry
     */
    private final TradeMemoField tradeMemo = new TradeMemoField();

    /**
     * References either the Original Order ID of the traded order, or the Quote ID of the quote that has traded
     */
    private final OriginalReferenceIdField originalReferenceId = new OriginalReferenceIdField();

    /**
     * Blank, except for cross trades. For cross trades, it will be Firm ID unless Participant requests it to be hidden.
     */
    private final IdCodeForTheCounterpartParticipantField idCodeForTheCounterpartParticipant = new IdCodeForTheCounterpartParticipantField();

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final StrategyGroupField strategyGroup = new StrategyGroupField();

    /**
     * Identifies the strategy Instrument ID that has traded in the system
     */
    private final StrategyInstrumentIdField strategyInstrumentId = new StrategyInstrumentIdField();

    /**
     * Verb of the strategy order as specified in the NT: Execution Notice message of the strategy
     */
    private final StrategyVerbSideField strategyVerbSide = new StrategyVerbSideField();

    /**
     * Trade number of the strategy order as specified in the NT message of the strategy
     */
    private final StrategyTradeNumberField strategyTradeNumber = new StrategyTradeNumberField();

    /**
     * ID of the leg of the strategy instrument. Maximum value of 40.
     */
    private final LegNumberField legNumber = new LegNumberField();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(instrument), List.<Field>of(traderId), List.<Field>of(referenceIdOrderIdOrQuoteId), List.<Field>of(verbSide), List.<Field>of(quantityTraded), List.<Field>of(tradePrice), List.<Field>of(tradingEngineTimestampOfTheTradeLocalHhmmss), clearingData.fields(), ownerData.fields(), List.<Field>of(specialTradeIndicator), List.<Field>of(priceType), List.<Field>of(tradeType), List.<Field>of(tradeNumber), List.<Field>of(tradeMemo), List.<Field>of(originalReferenceId), List.<Field>of(idCodeForTheCounterpartParticipant), List.<Field>of(strategyGroup), List.<Field>of(strategyInstrumentId), List.<Field>of(strategyVerbSide), List.<Field>of(strategyTradeNumber), List.<Field>of(legNumber)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a group
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * @return the ReferenceIdOrderIdOrQuoteId field
     */
    public ReferenceIdOrderIdOrQuoteIdField referenceIdOrderIdOrQuoteId() {
        return referenceIdOrderIdOrQuoteId;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * Number of contracts or shares
     *
     * @return the QuantityTraded field
     */
    public QuantityTradedField quantityTraded() {
        return quantityTraded;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return the TradingEngineTimestampOfTheTradeLocalHhmmss field
     */
    public TradingEngineTimestampOfTheTradeLocalHhmmssField tradingEngineTimestampOfTheTradeLocalHhmmss() {
        return tradingEngineTimestampOfTheTradeLocalHhmmss;
    }

    /**
     * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
     *
     * @return the SpecialTradeIndicator field
     */
    public SpecialTradeIndicatorField specialTradeIndicator() {
        return specialTradeIndicator;
    }

    /**
     * Must contain one of the following Price Types: C = Committed L = Limit (price set in message) O = At opening price M = At best opposite price (Top Order)
     *
     * @return the PriceType field
     */
    public PriceTypeField priceType() {
        return priceType;
    }

    /**
     * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Identifies the trade number for an Instrument and one day
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Text entered by the MOD when it is a manual trade entry
     *
     * @return the TradeMemo field
     */
    public TradeMemoField tradeMemo() {
        return tradeMemo;
    }

    /**
     * References either the Original Order ID of the traded order, or the Quote ID of the quote that has traded
     *
     * @return the OriginalReferenceId field
     */
    public OriginalReferenceIdField originalReferenceId() {
        return originalReferenceId;
    }

    /**
     * Blank, except for cross trades. For cross trades, it will be Firm ID unless Participant requests it to be hidden.
     *
     * @return the IdCodeForTheCounterpartParticipant field
     */
    public IdCodeForTheCounterpartParticipantField idCodeForTheCounterpartParticipant() {
        return idCodeForTheCounterpartParticipant;
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the StrategyGroup field
     */
    public StrategyGroupField strategyGroup() {
        return strategyGroup;
    }

    /**
     * Identifies the strategy Instrument ID that has traded in the system
     *
     * @return the StrategyInstrumentId field
     */
    public StrategyInstrumentIdField strategyInstrumentId() {
        return strategyInstrumentId;
    }

    /**
     * Verb of the strategy order as specified in the NT: Execution Notice message of the strategy
     *
     * @return the StrategyVerbSide field
     */
    public StrategyVerbSideField strategyVerbSide() {
        return strategyVerbSide;
    }

    /**
     * Trade number of the strategy order as specified in the NT message of the strategy
     *
     * @return the StrategyTradeNumber field
     */
    public StrategyTradeNumberField strategyTradeNumber() {
        return strategyTradeNumber;
    }

    /**
     * ID of the leg of the strategy instrument. Maximum value of 40.
     *
     * @return the LegNumber field
     */
    public LegNumberField legNumber() {
        return legNumber;
    }

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the OutgoingMessagesHeader record
     */
    public OutgoingMessagesHeader outgoingMessagesHeader() {
        return outgoingMessagesHeader;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 213)) {
            return false;
        }
        cursor += outgoingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!referenceIdOrderIdOrQuoteId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceIdOrderIdOrQuoteIdField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantityTraded.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityTradedField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!tradingEngineTimestampOfTheTradeLocalHhmmss.parse(data, cursor)) {
            return false;
        }
        cursor += TradingEngineTimestampOfTheTradeLocalHhmmssField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 146)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 96)) {
            return false;
        }
        cursor += ownerData.byteLength();
        if (!specialTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialTradeIndicatorField.BYTE_LENGTH;
        if (!priceType.parse(data, cursor)) {
            return false;
        }
        cursor += PriceTypeField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        cursor += 6; // padding
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!tradeMemo.parse(data, cursor)) {
            return false;
        }
        cursor += TradeMemoField.BYTE_LENGTH;
        if (!originalReferenceId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalReferenceIdField.BYTE_LENGTH;
        if (!idCodeForTheCounterpartParticipant.parse(data, cursor)) {
            return false;
        }
        cursor += IdCodeForTheCounterpartParticipantField.BYTE_LENGTH;
        if (!strategyGroup.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyGroupField.BYTE_LENGTH;
        if (!strategyInstrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyInstrumentIdField.BYTE_LENGTH;
        if (!strategyVerbSide.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyVerbSideField.BYTE_LENGTH;
        if (!strategyTradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyTradeNumberField.BYTE_LENGTH;
        return legNumber.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = referenceIdOrderIdOrQuoteId.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantityTraded.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradingEngineTimestampOfTheTradeLocalHhmmss.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = specialTradeIndicator.encode(data, cursor);
        cursor = priceType.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        if (buffer != null && buffer.length >= 148) {
            System.arraycopy(buffer, 142, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradeMemo.encode(data, cursor);
        cursor = originalReferenceId.encode(data, cursor);
        cursor = idCodeForTheCounterpartParticipant.encode(data, cursor);
        cursor = strategyGroup.encode(data, cursor);
        cursor = strategyInstrumentId.encode(data, cursor);
        cursor = strategyVerbSide.encode(data, cursor);
        cursor = strategyTradeNumber.encode(data, cursor);
        cursor = legNumber.encode(data, cursor);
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
        outgoingMessagesHeader.clear();
        clearingData.clear();
        ownerData.clear();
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
            case "Group" -> Optional.of(group);
            case "Instrument" -> Optional.of(instrument);
            case "TraderId" -> Optional.of(traderId);
            case "ReferenceIdOrderIdOrQuoteId" -> Optional.of(referenceIdOrderIdOrQuoteId);
            case "VerbSide" -> Optional.of(verbSide);
            case "QuantityTraded" -> Optional.of(quantityTraded);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradingEngineTimestampOfTheTradeLocalHhmmss" -> Optional.of(tradingEngineTimestampOfTheTradeLocalHhmmss);
            case "SpecialTradeIndicator" -> Optional.of(specialTradeIndicator);
            case "PriceType" -> Optional.of(priceType);
            case "TradeType" -> Optional.of(tradeType);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradeMemo" -> Optional.of(tradeMemo);
            case "OriginalReferenceId" -> Optional.of(originalReferenceId);
            case "IdCodeForTheCounterpartParticipant" -> Optional.of(idCodeForTheCounterpartParticipant);
            case "StrategyGroup" -> Optional.of(strategyGroup);
            case "StrategyInstrumentId" -> Optional.of(strategyInstrumentId);
            case "StrategyVerbSide" -> Optional.of(strategyVerbSide);
            case "StrategyTradeNumber" -> Optional.of(strategyTradeNumber);
            case "LegNumber" -> Optional.of(legNumber);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LegExecutionCancellationNotice message)) {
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
        if (!(other instanceof LegExecutionCancellationNotice message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
