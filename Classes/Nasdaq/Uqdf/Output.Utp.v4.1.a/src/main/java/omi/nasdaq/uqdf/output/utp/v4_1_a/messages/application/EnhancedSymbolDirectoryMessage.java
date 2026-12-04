package omi.nasdaq.uqdf.output.utp.v4_1_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.AuthenticityField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ConsolidatedPriorDayClosePriceField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ExchangeTradedProductFlagField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.FinancialStatusIndicatorField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.IssueNameField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.IssueSubtypeField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.IssueTypeField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ListingMarketOfficialPriorDayClosePriceField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.MarketCenterOriginatorField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.MarketTierField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.MinimumPriceIncrementField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.NewIssueIndicatorField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.OldSymbolField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ParticipantTokenField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ReasonForHaltField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.RegShoActionField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.RoundLotSizeField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.ShortSaleThresholdIndicatorField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.SipTimestampField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.SubMarketCenterIdField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.SymbolLongField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.TimestampField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.fields.TradingActionStateIndicatorField;
import omi.nasdaq.uqdf.output.utp.v4_1_a.types.Field;
import omi.nasdaq.uqdf.output.utp.v4_1_a.types.Message;
import omi.nasdaq.uqdf.output.utp.v4_1_a.types.PrintOptions;

/**
 * Represents the EnhancedSymbolDirectoryMessage message from the Output protocol.
 *
 * <p>Enhanced Symbol Directory Message, sent alongside the Current Symbol Directory Message, adding ETP, new issue, MPI tick, trading state, halt reason and Reg SHO fields</p>
 */
public final class EnhancedSymbolDirectoryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'F';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Enhanced Symbol Directory Message";

    /**
     * UTP participant or system that originated the message
     */
    private final MarketCenterOriginatorField marketCenterOriginator = new MarketCenterOriginatorField();

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     */
    private final SubMarketCenterIdField subMarketCenterId = new SubMarketCenterIdField();

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     */
    private final SipTimestampField sipTimestamp = new SipTimestampField();

    /**
     * Participant-provided timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Participant Token
     */
    private final ParticipantTokenField participantToken = new ParticipantTokenField();

    /**
     * Security symbol
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Old Symbol
     */
    private final OldSymbolField oldSymbol = new OldSymbolField();

    /**
     * Issue Name
     */
    private final IssueNameField issueName = new IssueNameField();

    /**
     * Issue Type
     */
    private final IssueTypeField issueType = new IssueTypeField();

    /**
     * Issue Subtype
     */
    private final IssueSubtypeField issueSubtype = new IssueSubtypeField();

    /**
     * Market Tier
     */
    private final MarketTierField marketTier = new MarketTierField();

    /**
     * Authenticity
     */
    private final AuthenticityField authenticity = new AuthenticityField();

    /**
     * Short Sale Threshold Indicator
     */
    private final ShortSaleThresholdIndicatorField shortSaleThresholdIndicator = new ShortSaleThresholdIndicatorField();

    /**
     * Round Lot Size (00001 to 99999)
     */
    private final RoundLotSizeField roundLotSize = new RoundLotSizeField();

    /**
     * Financial Status Indicator
     */
    private final FinancialStatusIndicatorField financialStatusIndicator = new FinancialStatusIndicatorField();

    /**
     * Exchange Traded Product (ETP) Indicator
     */
    private final ExchangeTradedProductFlagField exchangeTradedProductFlag = new ExchangeTradedProductFlagField();

    /**
     * New Issue Indicator
     */
    private final NewIssueIndicatorField newIssueIndicator = new NewIssueIndicatorField();

    /**
     * MPI Tick Rule
     */
    private final MinimumPriceIncrementField minimumPriceIncrement = new MinimumPriceIncrementField();

    /**
     * Trading Action Code
     */
    private final TradingActionStateIndicatorField tradingActionStateIndicator = new TradingActionStateIndicatorField();

    /**
     * Reason for Halt
     */
    private final ReasonForHaltField reasonForHalt = new ReasonForHaltField();

    /**
     * Reg SHO Action Rule 201
     */
    private final RegShoActionField regShoAction = new RegShoActionField();

    /**
     * RESERVED Consolidated Prior Day Close Price
     */
    private final ConsolidatedPriorDayClosePriceField consolidatedPriorDayClosePrice = new ConsolidatedPriorDayClosePriceField();

    /**
     * RESERVED Listing Market Official Prior Day Close Price
     */
    private final ListingMarketOfficialPriorDayClosePriceField listingMarketOfficialPriorDayClosePrice = new ListingMarketOfficialPriorDayClosePriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCenterOriginator, subMarketCenterId, sipTimestamp, timestampField, participantToken, symbolLong, oldSymbol, issueName, issueType, issueSubtype, marketTier, authenticity, shortSaleThresholdIndicator, roundLotSize, financialStatusIndicator, exchangeTradedProductFlag, newIssueIndicator, minimumPriceIncrement, tradingActionStateIndicator, reasonForHalt, regShoAction, consolidatedPriorDayClosePrice, listingMarketOfficialPriorDayClosePrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP participant or system that originated the message
     *
     * @return the MarketCenterOriginator field
     */
    public MarketCenterOriginatorField marketCenterOriginator() {
        return marketCenterOriginator;
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the SubMarketCenterId field
     */
    public SubMarketCenterIdField subMarketCenterId() {
        return subMarketCenterId;
    }

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     *
     * @return the SipTimestamp field
     */
    public SipTimestampField sipTimestamp() {
        return sipTimestamp;
    }

    /**
     * Participant-provided timestamp
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Participant Token
     *
     * @return the ParticipantToken field
     */
    public ParticipantTokenField participantToken() {
        return participantToken;
    }

    /**
     * Security symbol
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Old Symbol
     *
     * @return the OldSymbol field
     */
    public OldSymbolField oldSymbol() {
        return oldSymbol;
    }

    /**
     * Issue Name
     *
     * @return the IssueName field
     */
    public IssueNameField issueName() {
        return issueName;
    }

    /**
     * Issue Type
     *
     * @return the IssueType field
     */
    public IssueTypeField issueType() {
        return issueType;
    }

    /**
     * Issue Subtype
     *
     * @return the IssueSubtype field
     */
    public IssueSubtypeField issueSubtype() {
        return issueSubtype;
    }

    /**
     * Market Tier
     *
     * @return the MarketTier field
     */
    public MarketTierField marketTier() {
        return marketTier;
    }

    /**
     * Authenticity
     *
     * @return the Authenticity field
     */
    public AuthenticityField authenticity() {
        return authenticity;
    }

    /**
     * Short Sale Threshold Indicator
     *
     * @return the ShortSaleThresholdIndicator field
     */
    public ShortSaleThresholdIndicatorField shortSaleThresholdIndicator() {
        return shortSaleThresholdIndicator;
    }

    /**
     * Round Lot Size (00001 to 99999)
     *
     * @return the RoundLotSize field
     */
    public RoundLotSizeField roundLotSize() {
        return roundLotSize;
    }

    /**
     * Financial Status Indicator
     *
     * @return the FinancialStatusIndicator field
     */
    public FinancialStatusIndicatorField financialStatusIndicator() {
        return financialStatusIndicator;
    }

    /**
     * Exchange Traded Product (ETP) Indicator
     *
     * @return the ExchangeTradedProductFlag field
     */
    public ExchangeTradedProductFlagField exchangeTradedProductFlag() {
        return exchangeTradedProductFlag;
    }

    /**
     * New Issue Indicator
     *
     * @return the NewIssueIndicator field
     */
    public NewIssueIndicatorField newIssueIndicator() {
        return newIssueIndicator;
    }

    /**
     * MPI Tick Rule
     *
     * @return the MinimumPriceIncrement field
     */
    public MinimumPriceIncrementField minimumPriceIncrement() {
        return minimumPriceIncrement;
    }

    /**
     * Trading Action Code
     *
     * @return the TradingActionStateIndicator field
     */
    public TradingActionStateIndicatorField tradingActionStateIndicator() {
        return tradingActionStateIndicator;
    }

    /**
     * Reason for Halt
     *
     * @return the ReasonForHalt field
     */
    public ReasonForHaltField reasonForHalt() {
        return reasonForHalt;
    }

    /**
     * Reg SHO Action Rule 201
     *
     * @return the RegShoAction field
     */
    public RegShoActionField regShoAction() {
        return regShoAction;
    }

    /**
     * RESERVED Consolidated Prior Day Close Price
     *
     * @return the ConsolidatedPriorDayClosePrice field
     */
    public ConsolidatedPriorDayClosePriceField consolidatedPriorDayClosePrice() {
        return consolidatedPriorDayClosePrice;
    }

    /**
     * RESERVED Listing Market Official Prior Day Close Price
     *
     * @return the ListingMarketOfficialPriorDayClosePrice field
     */
    public ListingMarketOfficialPriorDayClosePriceField listingMarketOfficialPriorDayClosePrice() {
        return listingMarketOfficialPriorDayClosePrice;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return Optional.ofNullable(sipTimestamp.value());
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
        if (!marketCenterOriginator.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterOriginatorField.BYTE_LENGTH;
        if (!subMarketCenterId.parse(data, cursor)) {
            return false;
        }
        cursor += SubMarketCenterIdField.BYTE_LENGTH;
        if (!sipTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += SipTimestampField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!participantToken.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTokenField.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!oldSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += OldSymbolField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameField.BYTE_LENGTH;
        if (!issueType.parse(data, cursor)) {
            return false;
        }
        cursor += IssueTypeField.BYTE_LENGTH;
        if (!issueSubtype.parse(data, cursor)) {
            return false;
        }
        cursor += IssueSubtypeField.BYTE_LENGTH;
        if (!marketTier.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTierField.BYTE_LENGTH;
        if (!authenticity.parse(data, cursor)) {
            return false;
        }
        cursor += AuthenticityField.BYTE_LENGTH;
        if (!shortSaleThresholdIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleThresholdIndicatorField.BYTE_LENGTH;
        if (!roundLotSize.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotSizeField.BYTE_LENGTH;
        if (!financialStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialStatusIndicatorField.BYTE_LENGTH;
        if (!exchangeTradedProductFlag.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeTradedProductFlagField.BYTE_LENGTH;
        if (!newIssueIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NewIssueIndicatorField.BYTE_LENGTH;
        if (!minimumPriceIncrement.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumPriceIncrementField.BYTE_LENGTH;
        if (!tradingActionStateIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradingActionStateIndicatorField.BYTE_LENGTH;
        if (!reasonForHalt.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonForHaltField.BYTE_LENGTH;
        if (!regShoAction.parse(data, cursor)) {
            return false;
        }
        cursor += RegShoActionField.BYTE_LENGTH;
        if (!consolidatedPriorDayClosePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedPriorDayClosePriceField.BYTE_LENGTH;
        return listingMarketOfficialPriorDayClosePrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketCenterOriginator.encode(data, cursor);
        cursor = subMarketCenterId.encode(data, cursor);
        cursor = sipTimestamp.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = participantToken.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = oldSymbol.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
        cursor = issueType.encode(data, cursor);
        cursor = issueSubtype.encode(data, cursor);
        cursor = marketTier.encode(data, cursor);
        cursor = authenticity.encode(data, cursor);
        cursor = shortSaleThresholdIndicator.encode(data, cursor);
        cursor = roundLotSize.encode(data, cursor);
        cursor = financialStatusIndicator.encode(data, cursor);
        cursor = exchangeTradedProductFlag.encode(data, cursor);
        cursor = newIssueIndicator.encode(data, cursor);
        cursor = minimumPriceIncrement.encode(data, cursor);
        cursor = tradingActionStateIndicator.encode(data, cursor);
        cursor = reasonForHalt.encode(data, cursor);
        cursor = regShoAction.encode(data, cursor);
        cursor = consolidatedPriorDayClosePrice.encode(data, cursor);
        cursor = listingMarketOfficialPriorDayClosePrice.encode(data, cursor);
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
            case "MarketCenterOriginator" -> Optional.of(marketCenterOriginator);
            case "SubMarketCenterId" -> Optional.of(subMarketCenterId);
            case "SipTimestamp" -> Optional.of(sipTimestamp);
            case "Timestamp" -> Optional.of(timestampField);
            case "ParticipantToken" -> Optional.of(participantToken);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "OldSymbol" -> Optional.of(oldSymbol);
            case "IssueName" -> Optional.of(issueName);
            case "IssueType" -> Optional.of(issueType);
            case "IssueSubtype" -> Optional.of(issueSubtype);
            case "MarketTier" -> Optional.of(marketTier);
            case "Authenticity" -> Optional.of(authenticity);
            case "ShortSaleThresholdIndicator" -> Optional.of(shortSaleThresholdIndicator);
            case "RoundLotSize" -> Optional.of(roundLotSize);
            case "FinancialStatusIndicator" -> Optional.of(financialStatusIndicator);
            case "ExchangeTradedProductFlag" -> Optional.of(exchangeTradedProductFlag);
            case "NewIssueIndicator" -> Optional.of(newIssueIndicator);
            case "MinimumPriceIncrement" -> Optional.of(minimumPriceIncrement);
            case "TradingActionStateIndicator" -> Optional.of(tradingActionStateIndicator);
            case "ReasonForHalt" -> Optional.of(reasonForHalt);
            case "RegShoAction" -> Optional.of(regShoAction);
            case "ConsolidatedPriorDayClosePrice" -> Optional.of(consolidatedPriorDayClosePrice);
            case "ListingMarketOfficialPriorDayClosePrice" -> Optional.of(listingMarketOfficialPriorDayClosePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EnhancedSymbolDirectoryMessage message)) {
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
        if (!(other instanceof EnhancedSymbolDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
