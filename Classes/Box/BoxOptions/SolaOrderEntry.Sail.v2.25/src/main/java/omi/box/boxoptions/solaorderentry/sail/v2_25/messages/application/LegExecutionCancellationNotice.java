package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalClientMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionIdOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.CounterpartAccountTypeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.IdCodeForTheCounterpartParticipantField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.LegNumberField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.LiquidityStatusField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.OriginalReferenceIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PriceTypeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuantityTradedField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ReferenceIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.SpecialTradeIndicatorField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.StrategyGroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.StrategyInstrumentIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.StrategyTradeNumberField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.StrategyVerbSideField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TimeTradeHhmmssField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TradeMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TradeNumberField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TradePriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TradeTypeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TraderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.VerbSideField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.ClearingData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.OwnerData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the LegExecutionCancellationNotice message from the SolaOrderEntry protocol.
 *
 * <p>Stated by the guide as having the same number of bytes and format as NL, whose fields are written out here.</p>
 */
public final class LegExecutionCancellationNotice implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 257;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Leg Execution Cancellation Notice";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 252, 1, 253, 4 };

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     */
    private final ReferenceIdField referenceId = new ReferenceIdField();

    /**
     * Identifies an order/quote side B: Buy S: Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * Number of contracts or shares
     */
    private final QuantityTradedField quantityTraded = new QuantityTradedField();

    /**
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * HHMMSS
     */
    private final TimeTradeHhmmssField timeTradeHhmmss = new TimeTradeHhmmssField();

    /**
     * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
     */
    private final SpecialTradeIndicatorField specialTradeIndicator = new SpecialTradeIndicatorField();

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     */
    private final PriceTypeField priceType = new PriceTypeField();

    /**
     * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     */
    private final AuctionIdOptionalField auctionIdOptional = new AuctionIdOptionalField();

    /**
     * Identifies the trade number for an instrument and one day
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Stated inline as String (50)
     */
    private final TradeMemoField tradeMemo = new TradeMemoField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     */
    private final OriginalReferenceIdField originalReferenceId = new OriginalReferenceIdField();

    /**
     * Identifies a firm referenced in the SOLA® database
     */
    private final IdCodeForTheCounterpartParticipantField idCodeForTheCounterpartParticipant = new IdCodeForTheCounterpartParticipantField();

    /**
     * Indicates if the trade adds or removes liquidity M: Maker T: Taker [ ]: Trade is not eligible for Make or Take fee pricing structure
     */
    private final LiquidityStatusField liquidityStatus = new LiquidityStatusField();

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final StrategyGroupField strategyGroup = new StrategyGroupField();

    /**
     * Instrument identification within a Group
     */
    private final StrategyInstrumentIdField strategyInstrumentId = new StrategyInstrumentIdField();

    /**
     * Identifies an order/quote side B: Buy S: Sell
     */
    private final StrategyVerbSideField strategyVerbSide = new StrategyVerbSideField();

    /**
     * Identifies the trade number for an instrument and one day
     */
    private final StrategyTradeNumberField strategyTradeNumber = new StrategyTradeNumberField();

    /**
     * ID of the leg of the Complex Order Instrument. Maximum value of 16.
     */
    private final LegNumberField legNumber = new LegNumberField();

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     */
    private final CounterpartAccountTypeField counterpartAccountType = new CounterpartAccountTypeField();

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     */
    private final AdditionalClientMemoField additionalClientMemo = new AdditionalClientMemoField();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(group), List.<Field>of(instrumentOptional), List.<Field>of(traderId), List.<Field>of(referenceId), List.<Field>of(verbSide), List.<Field>of(quantityTraded), List.<Field>of(tradePrice), List.<Field>of(timeTradeHhmmss), clearingData.fields(), ownerData.fields(), List.<Field>of(specialTradeIndicator), List.<Field>of(priceType), List.<Field>of(tradeType), List.<Field>of(auctionIdOptional), List.<Field>of(tradeNumber), List.<Field>of(tradeMemo), List.<Field>of(originalReferenceId), List.<Field>of(idCodeForTheCounterpartParticipant), List.<Field>of(liquidityStatus), List.<Field>of(strategyGroup), List.<Field>of(strategyInstrumentId), List.<Field>of(strategyVerbSide), List.<Field>of(strategyTradeNumber), List.<Field>of(legNumber), List.<Field>of(counterpartAccountType), List.<Field>of(additionalClientMemo)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the InstrumentOptional field
     */
    public InstrumentOptionalField instrumentOptional() {
        return instrumentOptional;
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * @return the ReferenceId field
     */
    public ReferenceIdField referenceId() {
        return referenceId;
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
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
     * Price with format indicator and price mantissa Format indicator (1): If the format indicator is Alpha, it means that the price is negative (A means negative value with no decimal, B means negative value with 1 decimal, C means negative value with 2 decimals, etc.). If the format indicator is Numeric, it means that the price is positive (0 means positive value with no decimal, 1 means positive value with one decimal, 2 means positive value with 2 decimals, etc.). If the format indicator is set to spaces, it means that the price is not significant. Price mantissa (9): Represents the price value including the number of decimals defined in the format indicator. Examples: Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 Format indicator = A; Price mantissa = 3567838; Price = -3567838 Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * HHMMSS
     *
     * @return the TimeTradeHhmmss field
     */
    public TimeTradeHhmmssField timeTradeHhmmss() {
        return timeTradeHhmmss;
    }

    /**
     * Defines the type of trade A: As-Of-Trade B: Block Trade L: Late Trade O: Hidden Trade S: Size Adjustment Trade R: Floor Trade D: Customer Cross Order or Qualified Contingent Cross Order Applies to Solicitation, Facilitation and Floor Trade only: g: Contingent Trade (trade was not controlled against the NBBO)
     *
     * @return the SpecialTradeIndicator field
     */
    public SpecialTradeIndicatorField specialTradeIndicator() {
        return specialTradeIndicator;
    }

    /**
     * For regular order: L: Limit (price set in message) O: At Opening price W: At any price (Market Order)
     *
     * @return the PriceType field
     */
    public PriceTypeField priceType() {
        return priceType;
    }

    /**
     * Identifies the origin of the trade A: Traded during a Guaranteed Auction B: Solicitation Auction C: Facilitation Auction F: Traded during Continuous Trading following FIFO algorithm M: Trade entered by Market Operations O: Traded during Opening
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the AuctionIdOptional field
     */
    public AuctionIdOptionalField auctionIdOptional() {
        return auctionIdOptional;
    }

    /**
     * Identifies the trade number for an instrument and one day
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Stated inline as String (50)
     *
     * @return the TradeMemo field
     */
    public TradeMemoField tradeMemo() {
        return tradeMemo;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * @return the OriginalReferenceId field
     */
    public OriginalReferenceIdField originalReferenceId() {
        return originalReferenceId;
    }

    /**
     * Identifies a firm referenced in the SOLA® database
     *
     * @return the IdCodeForTheCounterpartParticipant field
     */
    public IdCodeForTheCounterpartParticipantField idCodeForTheCounterpartParticipant() {
        return idCodeForTheCounterpartParticipant;
    }

    /**
     * Indicates if the trade adds or removes liquidity M: Maker T: Taker [ ]: Trade is not eligible for Make or Take fee pricing structure
     *
     * @return the LiquidityStatus field
     */
    public LiquidityStatusField liquidityStatus() {
        return liquidityStatus;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the StrategyGroup field
     */
    public StrategyGroupField strategyGroup() {
        return strategyGroup;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the StrategyInstrumentId field
     */
    public StrategyInstrumentIdField strategyInstrumentId() {
        return strategyInstrumentId;
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the StrategyVerbSide field
     */
    public StrategyVerbSideField strategyVerbSide() {
        return strategyVerbSide;
    }

    /**
     * Identifies the trade number for an instrument and one day
     *
     * @return the StrategyTradeNumber field
     */
    public StrategyTradeNumberField strategyTradeNumber() {
        return strategyTradeNumber;
    }

    /**
     * ID of the leg of the Complex Order Instrument. Maximum value of 16.
     *
     * @return the LegNumber field
     */
    public LegNumberField legNumber() {
        return legNumber;
    }

    /**
     * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
     *
     * @return the CounterpartAccountType field
     */
    public CounterpartAccountTypeField counterpartAccountType() {
        return counterpartAccountType;
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * @return the AdditionalClientMemo field
     */
    public AdditionalClientMemoField additionalClientMemo() {
        return additionalClientMemo;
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
     * The guide states these fields once, as Owner Data, for every message that carries them.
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
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentOptional.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentOptionalField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!referenceId.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceIdField.BYTE_LENGTH;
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
        if (!timeTradeHhmmss.parse(data, cursor)) {
            return false;
        }
        cursor += TimeTradeHhmmssField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 190)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 119)) {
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
        if (!auctionIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdOptionalField.BYTE_LENGTH;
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
        if (!liquidityStatus.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityStatusField.BYTE_LENGTH;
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
        if (!legNumber.parse(data, cursor)) {
            return false;
        }
        cursor += LegNumberField.BYTE_LENGTH;
        if (!counterpartAccountType.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartAccountTypeField.BYTE_LENGTH;
        if (!additionalClientMemo.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalClientMemoField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = referenceId.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantityTraded.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = timeTradeHhmmss.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = specialTradeIndicator.encode(data, cursor);
        cursor = priceType.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = auctionIdOptional.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradeMemo.encode(data, cursor);
        cursor = originalReferenceId.encode(data, cursor);
        cursor = idCodeForTheCounterpartParticipant.encode(data, cursor);
        cursor = liquidityStatus.encode(data, cursor);
        cursor = strategyGroup.encode(data, cursor);
        cursor = strategyInstrumentId.encode(data, cursor);
        cursor = strategyVerbSide.encode(data, cursor);
        cursor = strategyTradeNumber.encode(data, cursor);
        cursor = legNumber.encode(data, cursor);
        cursor = counterpartAccountType.encode(data, cursor);
        cursor = additionalClientMemo.encode(data, cursor);
        if (buffer != null && buffer.length >= 257) {
            System.arraycopy(buffer, 252, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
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
            case "InstrumentOptional" -> Optional.of(instrumentOptional);
            case "TraderId" -> Optional.of(traderId);
            case "ReferenceId" -> Optional.of(referenceId);
            case "VerbSide" -> Optional.of(verbSide);
            case "QuantityTraded" -> Optional.of(quantityTraded);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TimeTradeHhmmss" -> Optional.of(timeTradeHhmmss);
            case "SpecialTradeIndicator" -> Optional.of(specialTradeIndicator);
            case "PriceType" -> Optional.of(priceType);
            case "TradeType" -> Optional.of(tradeType);
            case "AuctionIdOptional" -> Optional.of(auctionIdOptional);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradeMemo" -> Optional.of(tradeMemo);
            case "OriginalReferenceId" -> Optional.of(originalReferenceId);
            case "IdCodeForTheCounterpartParticipant" -> Optional.of(idCodeForTheCounterpartParticipant);
            case "LiquidityStatus" -> Optional.of(liquidityStatus);
            case "StrategyGroup" -> Optional.of(strategyGroup);
            case "StrategyInstrumentId" -> Optional.of(strategyInstrumentId);
            case "StrategyVerbSide" -> Optional.of(strategyVerbSide);
            case "StrategyTradeNumber" -> Optional.of(strategyTradeNumber);
            case "LegNumber" -> Optional.of(legNumber);
            case "CounterpartAccountType" -> Optional.of(counterpartAccountType);
            case "AdditionalClientMemo" -> Optional.of(additionalClientMemo);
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
